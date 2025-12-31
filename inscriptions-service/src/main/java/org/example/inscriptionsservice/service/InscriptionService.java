package org.example.inscriptionsservice.service;


import org.example.inscriptionsservice.dto.InscriptionRequestDTO;
import org.example.inscriptionsservice.enums.*;
import org.example.inscriptionsservice.model.*;
import org.example.inscriptionsservice.repository.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class InscriptionService {
    @Autowired
    private InscriptionRepository inscriptionRepository;
    @Autowired private InscriptionDocumentRepository documentRepository;
    @Autowired private CampaignService campaignService;
    @Autowired private StorageService storageService;
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    // Définir le nom du topic (le canal de communication)
    private static final String TOPIC = "notification-events";



    @Transactional
    public Inscription createDraftInscription(Long userId) {
        Campaign campaign = campaignService.findActiveCampaign(CampaignType.INSCRIPTION).orElseThrow(() -> new RuntimeException("Aucune campagne d'inscription ouverte."));
        if (inscriptionRepository.findByUserIdAndCampaignId(userId, campaign.getId()).isPresent()) {
            throw new RuntimeException("Vous avez déjà un dossier pour cette campagne.");
        }
        Inscription inscription = new Inscription();
        inscription.setUserId(userId); inscription.setCampaign(campaign); inscription.setStatus(InscriptionStatus.BROUILLON);
        return inscriptionRepository.save(inscription);
    }

    @Transactional
    public InscriptionDocument addDocument(Long inscriptionId, MultipartFile file, DocumentType documentType) {
        Inscription inscription = inscriptionRepository.findById(inscriptionId).orElseThrow(() -> new RuntimeException("Dossier non trouvé."));
        if (inscription.getStatus() != InscriptionStatus.BROUILLON) { throw new RuntimeException("Impossible d'ajouter un document à un dossier déjà soumis."); }
        String storagePath;
        try {
            storagePath = storageService.uploadFile(file, inscriptionId, documentType);
        } catch (Exception e) {
            throw new RuntimeException("Échec de l'upload du fichier: " + e.getMessage(), e);
        }
        InscriptionDocument document = new InscriptionDocument();
        document.setInscription(inscription); document.setDocumentType(documentType);
        document.setOriginalFilename(file.getOriginalFilename()); document.setStoragePath(storagePath);
        return documentRepository.save(document);
    }

    @Transactional
    public Inscription submitInscription(Long inscriptionId, InscriptionRequestDTO dto) {
        Inscription inscription = inscriptionRepository.findById(inscriptionId).orElseThrow(() -> new RuntimeException("Dossier non trouvé."));
        if (inscription.getStatus() != InscriptionStatus.BROUILLON) { throw new RuntimeException("Ce dossier a déjà été soumis."); }
        inscription.setDirectorId(dto.getDirectorId()); inscription.setThesisSubject(dto.getThesisSubject());
        inscription.setStatus(InscriptionStatus.AVIS_DIRECTEUR_EN_ATTENTE); inscription.setSubmissionDate(LocalDateTime.now());
        inscriptionRepository.save(inscription);

        Map<String, Object> event = new HashMap<>();
        event.put("type", "INSCRIPTION_SOUMISE_POUR_AVIS"); // Type d'événement
        event.put("inscriptionId", inscription.getId());
        event.put("doctorantId", inscription.getUserId());
        event.put("directorId", inscription.getDirectorId());

        // 3. Envoyer l'événement à Kafka
        kafkaTemplate.send(TOPIC, "inscription-" + inscriptionId, event);

        return inscription;
    }

    public Optional<Inscription> getInscriptionById(Long id) { return inscriptionRepository.findById(id); }
}
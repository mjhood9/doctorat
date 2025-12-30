package org.example.soutenancesservices.service;
import  org.example.soutenancesservices.enums.PrerequisiteType;

import org.example.soutenancesservices.enums.DefenseDocumentType;
import org.example.soutenancesservices.enums.DefenseStatus;

import org.example.soutenancesservices.model.DefenseRequest;
import org.example.soutenancesservices.model.PrerequisiteChecklist;
import org.example.soutenancesservices.repository.DefenseRequestRepository;
import org.example.soutenancesservices.repository.PrerequisiteChecklistRepository;
import org.example.soutenancesservices.dto.DefenseRequestSubmissionDTO;
import org.example.soutenancesservices.dto.SchedulingDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SoutenanceService {
    @Autowired
    private DefenseRequestRepository defenseRequestRepository;
    @Autowired
    private PrerequisiteChecklistRepository prerequisiteRepository;
    @Autowired
    private StorageService storageService;
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC = "notification-events";

    @Transactional
    public DefenseRequest createDraftRequest(Long userId) {
        if (defenseRequestRepository.findByUserId(userId).isPresent() && defenseRequestRepository.findByUserId(userId).get().getStatus() != DefenseStatus.TERMINEE) {
            throw new RuntimeException("Une demande de soutenance est déjà en cours pour ce doctorant.");
        }
        DefenseRequest request = new DefenseRequest();
        request.setUserId(userId);
        request.setStatus(DefenseStatus.BROUILLON);
        request = defenseRequestRepository.save(request);
        initializePrerequisites(request);
        return request;
    }
    
    @Transactional
    public DefenseRequest createDraftRequestWithDTO(DefenseRequestSubmissionDTO dto) {
        return createDraftRequest(dto.getUserId());
    }

    private void initializePrerequisites(DefenseRequest request) {
        prerequisiteRepository.save(new PrerequisiteChecklist(request, PrerequisiteType.PUBLICATIONS_Q1_Q2, 2));
        prerequisiteRepository.save(new PrerequisiteChecklist(request, PrerequisiteType.CONFERENCES, 2));
        prerequisiteRepository.save(new PrerequisiteChecklist(request, PrerequisiteType.FORMATION_HEURES, 200));
    }

    @Transactional
    public DefenseRequest submitRequest(Long requestId, MultipartFile manuscriptFile) throws Exception {
        DefenseRequest request = defenseRequestRepository.findById(requestId).orElseThrow(() -> new RuntimeException("Demande non trouvée."));
        if (request.getStatus() != DefenseStatus.BROUILLON)
            throw new RuntimeException("Seule une demande en brouillon peut être soumise.");


        String manuscriptPath = storageService.uploadFile(manuscriptFile, requestId, DefenseDocumentType.MANUSCRIT_THESE);
        request.setThesisManuscriptPath(manuscriptPath);
        request.setStatus(DefenseStatus.PREREQUIS_EN_VALIDATION);
        defenseRequestRepository.save(request);

        // Send notification event
        Map<String, Object> event = new HashMap<>();
        event.put("type", "DEFENSE_SUBMITTED");
        event.put("defenseRequestId", request.getId());
        event.put("userId", request.getUserId());
        kafkaTemplate.send(TOPIC, "defense-" + requestId, event);

        return request;
    }

    @Transactional
    public PrerequisiteChecklist validatePrerequisite(Long requestId, PrerequisiteType type, Integer validatedValue) {
        PrerequisiteChecklist prerequisite = prerequisiteRepository.findByDefenseRequestIdAndType(requestId, type)
                .orElseThrow(() -> new RuntimeException("Prérequis non trouvé."));
        prerequisite.setValidatedValue(validatedValue);
        prerequisite.setIsValidated(validatedValue >= prerequisite.getRequiredValue());
        prerequisiteRepository.save(prerequisite);
        checkAllPrerequisitesValidated(requestId);
        return prerequisite;
    }

    @Transactional
    public DefenseRequest scheduleDefense(Long requestId, SchedulingDTO schedulingDTO) {
        DefenseRequest request = defenseRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Demande de soutenance non trouvée."));
        
        if (request.getStatus() != DefenseStatus.PREREQUIS_VALIDES) {
            throw new RuntimeException("La demande de soutenance doit avoir tous ses prérequis validés avant la planification.");
        }
        
        request.setDefenseDatetime(schedulingDTO.getDefenseDateTime());
        request.setDefenseLocation(schedulingDTO.getLocation());
        request.setStatus(DefenseStatus.TERMINEE); // ou un autre statut approprié
        
        DefenseRequest savedRequest = defenseRequestRepository.save(request);

        // Send notification event for scheduled defense
        Map<String, Object> event = new HashMap<>();
        event.put("type", "DEFENSE_SCHEDULED");
        event.put("defenseRequestId", savedRequest.getId());
        event.put("userId", savedRequest.getUserId());
        event.put("defenseDateTime", savedRequest.getDefenseDatetime());
        event.put("location", savedRequest.getDefenseLocation());
        kafkaTemplate.send(TOPIC, "defense-" + requestId, event);
        
        return savedRequest;
    }
    
    private void checkAllPrerequisitesValidated(Long requestId) {
        List<PrerequisiteChecklist> all = prerequisiteRepository.findByDefenseRequestId(requestId);
        boolean allValidated = all.stream().allMatch(p -> p.getIsValidated() != null && p.getIsValidated());
        if (allValidated) {
            DefenseRequest request = defenseRequestRepository.findById(requestId).get();
            request.setStatus(DefenseStatus.PREREQUIS_VALIDES);
            defenseRequestRepository.save(request);
            // Notifier le directeur pour qu'il propose le jury
            Map<String, Object> event = new HashMap<>();
            event.put("type", "DEFENSE_PREREQUIS_VALIDATED");
            event.put("defenseRequestId", requestId);
            event.put("userId", request.getUserId());
            kafkaTemplate.send(TOPIC, "defense-" + requestId, event);
        }
    }
    
    public java.util.Optional<DefenseRequest> getDefenseRequestById(Long id) {
        return defenseRequestRepository.findById(id);
    }

}
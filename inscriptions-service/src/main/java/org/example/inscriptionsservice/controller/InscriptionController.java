package org.example.inscriptionsservice.controller;


import jakarta.validation.Valid;
import org.example.inscriptionsservice.dto.InscriptionRequestDTO;
import org.example.inscriptionsservice.enums.DocumentType;
import org.example.inscriptionsservice.model.Inscription;
import org.example.inscriptionsservice.service.InscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/api/inscriptions")
public class InscriptionController {
    @Autowired
    private InscriptionService inscriptionService;
    @PostMapping("/draft") public ResponseEntity<Inscription> createDraft(@RequestParam Long userId) {
        Inscription draft = inscriptionService.createDraftInscription(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(draft);
    }
    @PostMapping("/{id}/documents") public ResponseEntity<?> addDocument(@PathVariable Long id, @RequestParam("file") MultipartFile file, @RequestParam("type") DocumentType documentType) {
        try { return ResponseEntity.ok(inscriptionService.addDocument(id, file, documentType)); }
        catch (IllegalArgumentException e) { return ResponseEntity.badRequest().body(e.getMessage()); }
        catch (Exception e) { return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors du téléversement."); }
    }
    @PostMapping("/{id}/submit") public ResponseEntity<Inscription> submitInscription(@PathVariable Long id, @Valid @RequestBody InscriptionRequestDTO submissionDetails) {
        return ResponseEntity.ok(inscriptionService.submitInscription(id, submissionDetails));
    }
    @GetMapping("/{id}") public ResponseEntity<Inscription> getInscriptionStatus(@PathVariable Long id) {
        return inscriptionService.getInscriptionById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
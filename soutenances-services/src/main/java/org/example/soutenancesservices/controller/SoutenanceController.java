package org.example.soutenancesservices.controller;


import org.example.soutenancesservices.dto.DefenseRequestSubmissionDTO;
import org.example.soutenancesservices.dto.SchedulingDTO;
import org.example.soutenancesservices.enums.PrerequisiteType;
import org.example.soutenancesservices.model.DefenseRequest;
import org.example.soutenancesservices.model.PrerequisiteChecklist;
import org.example.soutenancesservices.service.SoutenanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/soutenances")
public class SoutenanceController {
    @Autowired
    private SoutenanceService soutenanceService;

    @PostMapping("/draft") public ResponseEntity<DefenseRequest> createDraft(@RequestParam Long userId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(soutenanceService.createDraftRequest(userId));
    }
    
    @PostMapping("/draft-dto") public ResponseEntity<DefenseRequest> createDraftWithDTO(@RequestBody DefenseRequestSubmissionDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(soutenanceService.createDraftRequestWithDTO(dto));
    }

    @PostMapping("/{id}/submit") public ResponseEntity<?> submitRequest(@PathVariable Long id, @RequestParam("manuscript") MultipartFile manuscript) {
        try { return ResponseEntity.ok(soutenanceService.submitRequest(id, manuscript)); }
        catch (Exception e) { return ResponseEntity.badRequest().body(e.getMessage()); }
    }

    @PutMapping("/{id}/prerequisites") public ResponseEntity<PrerequisiteChecklist> validatePrerequisite(
            @PathVariable Long id, @RequestParam PrerequisiteType type, @RequestParam Integer value) {
        return ResponseEntity.ok(soutenanceService.validatePrerequisite(id, type, value));
    }
    
    @PostMapping("/{id}/schedule") public ResponseEntity<DefenseRequest> scheduleDefense(@PathVariable Long id, @RequestBody SchedulingDTO schedulingDTO) {
        return ResponseEntity.ok(soutenanceService.scheduleDefense(id, schedulingDTO));
    }

}
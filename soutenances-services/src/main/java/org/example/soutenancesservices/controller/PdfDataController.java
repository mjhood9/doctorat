package org.example.soutenancesservices.controller;

import org.example.soutenancesservices.model.DefenseRequest;
import org.example.soutenancesservices.service.SoutenanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/pdf-data")
public class PdfDataController {

    @Autowired
    private SoutenanceService soutenanceService;
    // On suppose que vous avez un UserServiceClient pour récupérer les infos de l'utilisateur
    @Autowired
    private org.example.soutenancesservices.client.UserServiceClient userServiceClient;

    @GetMapping("/defense-authorization/{defenseRequestId}")
    public ResponseEntity<Map<String, Object>> getDefenseAuthorizationData(@PathVariable Long defenseRequestId) {
        DefenseRequest request = soutenanceService.getDefenseRequestById(defenseRequestId)
                .orElseThrow(() -> new RuntimeException("Demande de soutenance non trouvée."));

        // Récupérer les infos de l'utilisateur depuis le User Service
        Map<String, Object> userInfo = userServiceClient.getUserInfoById(request.getUserId()); // Vous devez créer cette méthode dans le client Feign

        Map<String, Object> pdfData = new HashMap<>();
        pdfData.put("doctorantName", userInfo.get("fullName")); // ex: "Ahmed Alami"
        pdfData.put("defenseDate", request.getDefenseDatetime());
        pdfData.put("defenseLocation", request.getDefenseLocation());
        pdfData.put("authorizationDate", java.time.LocalDate.now()); // Date du jour

        return ResponseEntity.ok(pdfData);
    }
}
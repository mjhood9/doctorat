package org.example.notificationsservices.listener;


import lombok.extern.slf4j.Slf4j;
import org.example.notificationsservices.Service.EmailService;
import org.example.notificationsservices.client.UserServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Slf4j
public class NotificationKafkaListener {

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserServiceClient userServiceClient;

    @KafkaListener(topics = "notification-events", groupId = "notification-service-group")
    public void handleNotificationEvent(Map<String, Object> event) {
        String eventType = (String) event.get("type");
        log.info("Événement reçu : {}", eventType);

        switch (eventType) {
            case "INSCRIPTION_SOUMISE_POUR_AVIS":
                handleInscriptionSoumisePourAvis(event);
                break;
            case "SOUTENANCE_AUTORISEE":
                handleSoutenanceAutorisee(event);
                break;
            case "DEFENSE_SUBMITTED":
                handleDefenseSubmitted(event);
                break;
            case "DEFENSE_SCHEDULED":
                handleDefenseScheduled(event);
                break;
            case "DEFENSE_PREREQUIS_VALIDATED":
                handleDefensePrereqisValidated(event);
                break;
        }
    }

    private void handleInscriptionSoumisePourAvis(Map<String, Object> event) {
        Long directorId = ((Number) event.get("directorId")).longValue();
        try {
            String directorEmail = userServiceClient.getUserEmailById(directorId);
            emailService.sendEmail(directorEmail, "Nouvelle inscription à valider", "Un nouveau dossier vous a été soumis...");
        } catch (Exception e) {
            log.error("Impossible d'envoyer l'email au directeur {}", directorId, e);
        }
    }

    private void handleSoutenanceAutorisee(Map<String, Object> event) {
        Long doctorantId = ((Number) event.get("doctorantId")).longValue();
        try {
            String doctorantEmail = userServiceClient.getUserEmailById(doctorantId);

            // PLUS DE GÉNÉRATION DE PDF ICI
            // On envoie juste une notification simple
            emailService.sendEmail(
                doctorantEmail,
                "Autorisation de Soutenance Accordée",
                "Félicitations ! Votre demande de soutenance a été autorisée. Vous pouvez désormais télécharger l'autorisation officielle depuis votre espace sur le portail."
            );
            log.info("Notification d'autorisation envoyée au doctorant {}", doctorantId);

        } catch (Exception e) {
            log.error("Impossible de traiter l'événement SOUTENANCE_AUTORISEE", e);
        }
    }

    private void handleDefenseSubmitted(Map<String, Object> event) {
        Long userId = ((Number) event.get("userId")).longValue();
        Long defenseRequestId = ((Number) event.get("defenseRequestId")).longValue();
        try {
            String userEmail = userServiceClient.getUserEmailById(userId);
            emailService.sendEmail(
                userEmail,
                "Demande de Soutenance Soumise",
                "Votre demande de soutenance a été soumise avec succès et est en cours de validation des prérequis."
            );
            log.info("Notification de soumission de défense envoyée à l'utilisateur {}", userId);
        } catch (Exception e) {
            log.error("Impossible de traiter l'événement DEFENSE_SUBMITTED pour l'utilisateur {}", userId, e);
        }
    }

    private void handleDefenseScheduled(Map<String, Object> event) {
        Long userId = ((Number) event.get("userId")).longValue();
        try {
            String userEmail = userServiceClient.getUserEmailById(userId);
            String dateTime = event.get("defenseDateTime").toString();
            String location = (String) event.get("location");
            emailService.sendEmail(
                userEmail,
                "Soutenance Planifiée",
                "Votre soutenance a été planifiée pour le " + dateTime + " à " + location + ". Veuillez vous préparer en conséquence."
            );
            log.info("Notification de planification de défense envoyée à l'utilisateur {}", userId);
        } catch (Exception e) {
            log.error("Impossible de traiter l'événement DEFENSE_SCHEDULED pour l'utilisateur {}", userId, e);
        }
    }

    private void handleDefensePrereqisValidated(Map<String, Object> event) {
        Long userId = ((Number) event.get("userId")).longValue();
        try {
            String userEmail = userServiceClient.getUserEmailById(userId);
            emailService.sendEmail(
                userEmail,
                "Prérequis de Soutenance Validés",
                "Tous vos prérequis pour la soutenance ont été validés. Vous pouvez maintenant procéder à la planification de votre soutenance."
            );
            log.info("Notification de validation des prérequis envoyée à l'utilisateur {}", userId);
        } catch (Exception e) {
            log.error("Impossible de traiter l'événement DEFENSE_PREREQUIS_VALIDATED pour l'utilisateur {}", userId, e);
        }
    }

    private void handleSoutenanceSoumisePourAvis(Map<String, Object> event) { /* ... inchangé ... */ }
}
package org.example.notificationsservices.Service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
@Slf4j
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    /**
     * Envoie un email au format HTML avec une pièce jointe.
     *
     * @param to L'adresse email du destinataire.
     * @param subject Le sujet de l'email.
     * @param htmlBody Le corps du message au format HTML.
     * @param attachmentName Le nom du fichier à afficher dans l'email.
     * @param attachmentBytes Le contenu du fichier sous forme de tableau de bytes.
     */
    public void sendHtmlEmailWithAttachment(String to, String subject, String htmlBody, String attachmentName, byte[] attachmentBytes) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            // Le 'true' indique que nous avons besoin d'un message multipart (pour les pièces jointes)
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            // Le 'true' indique que le contenu est de l'HTML
            helper.setText(htmlBody, true);

            // Ajout de la pièce jointe
            helper.addAttachment(attachmentName, new ByteArrayResource(attachmentBytes));

            mailSender.send(message);
            log.info("Email HTML avec pièce jointe envoyé à {}", to);

        } catch (MessagingException e) {
            log.error("Erreur lors de l'envoi de l'email HTML à {} : {}", to, e.getMessage());
            throw new RuntimeException("Échec de l'envoi de l'email HTML.", e);
        }
    }
    
    /**
     * Envoie un email simple sans pièce jointe.
     * 
     * @param to L'adresse email du destinataire
     * @param subject Le sujet de l'email
     * @param text Le corps du message
     */
    public void sendEmail(String to, String subject, String text) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text, true);
            
            mailSender.send(message);
            log.info("Email envoyé à {}", to);
        } catch (MessagingException e) {
            log.error("Erreur lors de l'envoi de l'email à {} : {}", to, e.getMessage());
            throw new RuntimeException("Échec de l'envoi de l'email.", e);
        }
    }
}
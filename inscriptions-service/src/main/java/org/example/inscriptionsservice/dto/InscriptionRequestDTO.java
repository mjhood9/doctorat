package org.example.inscriptionsservice.dto;

import jakarta.validation.constraints.NotBlank;
import org.jetbrains.annotations.NotNull;





public class InscriptionRequestDTO {

    @NotNull
    private Long directorId;

    @NotBlank(message = "Le sujet de thèse est obligatoire.")
    private String thesisSubject;

    // Getters et Setters
    public Long getDirectorId() { return directorId; }
    public void setDirectorId(Long directorId) { this.directorId = directorId; }
    public String getThesisSubject() { return thesisSubject; }
    public void setThesisSubject(String thesisSubject) { this.thesisSubject = thesisSubject; }
}
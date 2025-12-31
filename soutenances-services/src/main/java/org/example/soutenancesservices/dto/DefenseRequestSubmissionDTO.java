package org.example.soutenancesservices.dto;

import jakarta.validation.constraints.NotNull;

public class DefenseRequestSubmissionDTO {
    
    @NotNull(message = "L'ID de l'utilisateur est requis.")
    private Long userId;
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
}

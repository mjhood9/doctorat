package org.example.soutenancesservices.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class SchedulingDTO {
    
    @NotNull(message = "L'ID de la demande de soutenance est requis.")
    private Long defenseRequestId;
    
    @NotNull(message = "La date et heure de soutenance sont requises.")
    private LocalDateTime defenseDateTime;
    
    @NotNull(message = "Le lieu de soutenance est requis.")
    private String location;
    
    // Getters and setters
    public Long getDefenseRequestId() {
        return defenseRequestId;
    }
    
    public void setDefenseRequestId(Long defenseRequestId) {
        this.defenseRequestId = defenseRequestId;
    }
    
    public LocalDateTime getDefenseDateTime() {
        return defenseDateTime;
    }
    
    public void setDefenseDateTime(LocalDateTime defenseDateTime) {
        this.defenseDateTime = defenseDateTime;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
}

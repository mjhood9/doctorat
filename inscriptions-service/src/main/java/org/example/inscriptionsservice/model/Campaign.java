package org.example.inscriptionsservice.model;


import jakarta.persistence.*;
import lombok.Data;
import org.example.inscriptionsservice.enums.CampaignType;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "campaigns")
public class Campaign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @Column(nullable = false) private String name;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private CampaignType type;
    @Column(name = "opening_date", nullable = false) private LocalDateTime openingDate;
    @Column(name = "closing_date", nullable = false) private LocalDateTime closingDate;
    // Getters et Setters...
}
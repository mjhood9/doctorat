package org.example.inscriptionsservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.*;
import lombok.Data;
import org.example.inscriptionsservice.enums.InscriptionStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "inscriptions")
public class Inscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "user_id", nullable = false) private Long userId;
    @Column(name = "director_id") private Long directorId;
    @Column(name = "thesis_subject", columnDefinition = "TEXT") private String thesisSubject;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private InscriptionStatus status;
    @Column(name = "submission_date") private LocalDateTime submissionDate;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "campaign_id", nullable = false) private Campaign campaign;
    @OneToMany(mappedBy = "inscription", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY) @JsonIgnore
    private List<InscriptionDocument> documents = new ArrayList<>();
    // Constructeurs, Getters, Setters et méthodes utilitaires (addDocument, removeDocument)...
}
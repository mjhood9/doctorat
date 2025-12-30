package org.example.soutenancesservices.model;
import  org.example.soutenancesservices.enums.DefenseStatus;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "defense_requests")
public class DefenseRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "user_id", nullable = false) private Long userId;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private DefenseStatus status;
    @Column(name = "thesis_manuscript_path") private String thesisManuscriptPath;
    @Column(name = "defense_datetime") private LocalDateTime defenseDatetime;
    @Column(name = "defense_location") private String defenseLocation;
    @OneToMany(mappedBy = "defenseRequest", cascade = CascadeType.ALL, orphanRemoval = true) @JsonIgnore
    private List<PrerequisiteChecklist> prerequisites = new ArrayList<>();
    @OneToMany(mappedBy = "defenseRequest", cascade = CascadeType.ALL, orphanRemoval = true) @JsonIgnore
    private List<JuryMember> juryMembers = new ArrayList<>();
    @OneToMany(mappedBy = "defenseRequest", cascade = CascadeType.ALL, orphanRemoval = true) @JsonIgnore
    private List<DefenseDocument> documents = new ArrayList<>();

}
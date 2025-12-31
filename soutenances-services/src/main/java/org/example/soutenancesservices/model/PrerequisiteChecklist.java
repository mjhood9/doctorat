package org.example.soutenancesservices.model;

import jakarta.persistence.*;
import lombok.Data;
import org.example.soutenancesservices.enums.PrerequisiteType;

@Entity
@Data
@Table(name = "prerequisite_checklist")
public class PrerequisiteChecklist {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "defense_request_id", nullable = false)
    private DefenseRequest defenseRequest;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private PrerequisiteType type;
    @Column(name = "required_value", nullable = false) private Integer requiredValue;
    @Column(name = "validated_value") private Integer validatedValue;
    @Column(name = "is_validated") private Boolean isValidated = false;

    // Constructors
    public PrerequisiteChecklist() {}
    
    public PrerequisiteChecklist(DefenseRequest defenseRequest, PrerequisiteType type, Integer requiredValue) {
        this.defenseRequest = defenseRequest;
        this.type = type;
        this.requiredValue = requiredValue;
    }
}
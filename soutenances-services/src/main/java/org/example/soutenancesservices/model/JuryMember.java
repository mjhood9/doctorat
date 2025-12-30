package org.example.soutenancesservices.model;
import org.example.soutenancesservices.enums.*;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "jury_members")
public class JuryMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "defense_request_id", nullable = false)
    private DefenseRequest defenseRequest;
    @Column(nullable = false) private String name;
    @Column(name = "member_user_id") private Long memberUserId; // Si le membre est un utilisateur du système
    @Enumerated(EnumType.STRING) @Column(nullable = false) private JuryRole role;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private JuryMemberStatus status;
    // Constructeurs, Getters, Setters...
}

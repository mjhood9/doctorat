package org.example.soutenancesservices.repository;


import org.example.soutenancesservices.model.JuryMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository pour l'entité JuryMember.
 * Fournit des méthodes pour interagir avec la table des membres du jury.
 */
@Repository
public interface JuryMemberRepository extends JpaRepository<JuryMember, Long> {


    List<JuryMember> findByDefenseRequestId(Long defenseRequestId);
}
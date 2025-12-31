package org.example.soutenancesservices.repository;

import org.example.soutenancesservices.enums.PrerequisiteType;
import org.example.soutenancesservices.model.PrerequisiteChecklist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface PrerequisiteChecklistRepository extends JpaRepository<PrerequisiteChecklist, Long> {


    Optional<PrerequisiteChecklist> findByDefenseRequestIdAndType(Long defenseRequestId, PrerequisiteType type);


    List<PrerequisiteChecklist> findByDefenseRequestId(Long defenseRequestId);
}
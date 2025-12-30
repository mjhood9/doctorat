package org.example.soutenancesservices.repository;


import org.example.soutenancesservices.enums.DefenseDocumentType;
import org.example.soutenancesservices.model.DefenseDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository pour l'entité DefenseDocument.
 * Fournit des méthodes pour interagir avec la table des documents de soutenance.
 */
@Repository
public interface DefenseDocumentRepository extends JpaRepository<DefenseDocument, Long> {

    /**
     * Trouve un document spécifique pour une demande de soutenance.
     * Utile pour vérifier si un document obligatoire a été fourni.
     * @param defenseRequestId L'ID de la demande de soutenance.
     * @param documentType Le type de document (ex: MANUSCRIT_THESE).
     * @return Un Optional contenant le document trouvé, ou vide.
     */
    Optional<DefenseDocument> findByDefenseRequestIdAndDocumentType(Long defenseRequestId, DefenseDocumentType documentType);

    /**
     * Trouve tous les documents associés à une demande de soutenance.
     * @param defenseRequestId L'ID de la demande de soutenance.
     * @return Une liste de tous les documents pour cette demande.
     */
    List<DefenseDocument> findByDefenseRequestId(Long defenseRequestId);
}
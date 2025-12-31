package org.example.inscriptionsservice.repository;

import org.example.inscriptionsservice.model.InscriptionDocument;
import org.springframework.data.jpa.repository.JpaRepository;
public interface InscriptionDocumentRepository extends JpaRepository<InscriptionDocument, Long> {}
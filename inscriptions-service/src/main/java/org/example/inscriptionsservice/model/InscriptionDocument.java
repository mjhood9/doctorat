package org.example.inscriptionsservice.model;

import lombok.Data;
import org.example.inscriptionsservice.enums.DocumentType;
import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "inscription_documents")
@Data
public class InscriptionDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "inscription_id", nullable = false) private Inscription inscription;
    @Enumerated(EnumType.STRING) @Column(name = "document_type", nullable = false) private DocumentType documentType;
    @Column(name = "original_filename", nullable = false) private String originalFilename;
    @Column(name = "storage_path", nullable = false, unique = true) private String storagePath;
    @Column(name = "upload_date") private LocalDateTime uploadDate;
    // Getters et Setters...
}
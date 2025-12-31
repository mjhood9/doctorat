package org.example.soutenancesservices.model;
import org.example.soutenancesservices.enums.DefenseDocumentType;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "defense_documents")
public class DefenseDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "defense_request_id", nullable = false)
    private DefenseRequest defenseRequest;
    @Enumerated(EnumType.STRING) @Column(name = "document_type", nullable = false) private DefenseDocumentType documentType;
    @Column(name = "original_filename", nullable = false) private String originalFilename;
    @Column(name = "storage_path", nullable = false, unique = true) private String storagePath;

}
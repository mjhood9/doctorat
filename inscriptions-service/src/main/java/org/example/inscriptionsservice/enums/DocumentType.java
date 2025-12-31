package org.example.inscriptionsservice.enums;

import java.util.Arrays;
import java.util.List;
public enum DocumentType {
    CV("application/pdf", "image/jpeg", "image/png"),
    LETTRE_MOTIVATION("application/pdf"),
    DIPLOME("application/pdf"),
    ATTESTATION("application/pdf");
    private final List<String> allowedMimeTypes;
    DocumentType(String... mimeTypes) { this.allowedMimeTypes = Arrays.asList(mimeTypes); }
    public boolean isMimeTypeAllowed(String mimeType) { return allowedMimeTypes.contains(mimeType); }
}
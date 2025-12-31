package org.example.soutenancesservices.enums;

import java.util.Arrays;
import java.util.List;

public enum DefenseDocumentType {
    MANUSCRIT_THESE("application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"),
    RAPPORT_ANTI_PLAGIAT("application/pdf"),
    RAPPORT_PUBLICATIONS("application/pdf"),
    ATTESTATIONS_FORMATIONS("application/pdf", "image/jpeg", "image/png");
    
    private final List<String> allowedMimeTypes;
    
    DefenseDocumentType(String... mimeTypes) {
        this.allowedMimeTypes = Arrays.asList(mimeTypes);
    }
    
    public boolean isMimeTypeAllowed(String mimeType) {
        return mimeType != null && allowedMimeTypes.contains(mimeType);
    }
    
    public List<String> getAllowedMimeTypes() {
        return allowedMimeTypes;
    }
}
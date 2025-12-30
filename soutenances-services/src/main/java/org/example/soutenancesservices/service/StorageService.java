package org.example.soutenancesservices.service;


import io.minio.*;
import io.minio.http.Method;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.example.soutenancesservices.enums.DefenseDocumentType;

import java.util.UUID;

/**
 * Service responsable du stockage et de la récupération de fichiers sur MinIO.
 */
@Service
public class StorageService {

    private static final Logger logger = LoggerFactory.getLogger(StorageService.class);

    private final MinioClient minioClient;
    private final String bucketName;

    /**
     * Constructeur : configure le client MinIO et s'assure que le bucket existe.
     * @param endpoint URL du service MinIO (ex: http://minio:9000)
     * @param accessKey Clé d'accès
     * @param secretKey Clé secrète
     * @param bucketName Nom du bucket à utiliser
     */
    public StorageService(@Value("${minio.endpoint}") String endpoint,
                          @Value("${minio.access-key}") String accessKey,
                          @Value("${minio.secret-key}") String secretKey,
                          @Value("${minio.bucket-name}") String bucketName) {
        this.minioClient = MinioClient.builder()
                .endpoint(endpoint)
                .credentials(accessKey, secretKey)
                .build();
        this.bucketName = bucketName;

        // Crée le bucket s'il n'existe pas au démarrage du service
        try {
            boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (!found) {
                logger.info("Bucket '{}' non trouvé, création en cours...", bucketName);
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
                logger.info("Bucket '{}' créé avec succès.", bucketName);
            } else {
                logger.info("Bucket '{}' déjà existant.", bucketName);
            }
        } catch (Exception e) {
            logger.error("Erreur lors de la vérification/création du bucket '{}': {}", bucketName, e.getMessage());
            throw new RuntimeException("Impossible d'initialiser le service de stockage MinIO.", e);
        }
    }

    /**
     * Téléverse un fichier sur MinIO.
     * @param file Le fichier à téléverser (depuis une requête HTTP)
     * @param entityId L'ID de l'entité parente (ex: inscriptionId, defenseRequestId)
     * @param documentType Le type de document, pour la validation du format
     * @return Le chemin de stockage unique du fichier dans MinIO
     * @throws Exception en cas d'erreur de format ou de téléversement
     */
    public String uploadFile(MultipartFile file, Long entityId, DefenseDocumentType documentType) throws Exception {
        // 1. Validation du format du fichier
        String contentType = file.getContentType();
        if (contentType == null || !documentType.isMimeTypeAllowed(contentType)) {
            throw new IllegalArgumentException(
                    String.format("Format de fichier non autorisé pour %s. Type reçu: %s, Formats attendus: %s",
                            documentType, contentType, documentType.getAllowedMimeTypes())
            );
        }

        // 2. Génération d'un nom de fichier unique pour éviter les collisions
        String originalFilename = file.getOriginalFilename();
        // Le chemin sera de la forme: "inscriptions/123/uuid-mon-cv.pdf"
        String uniqueFileName = String.format("%s/%d/%s-%s",
                "defenses",
                entityId,
                UUID.randomUUID(),
                originalFilename
        );

        // 3. Téléversement effectif du fichier vers MinIO
        try {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(uniqueFileName)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .contentType(contentType)
                            .build()
            );
            logger.info("Fichier '{}' téléversé avec succès dans le bucket '{}' sous le nom '{}'", originalFilename, bucketName, uniqueFileName);
            return uniqueFileName;
        } catch (Exception e) {
            logger.error("Échec du téléversement du fichier '{}': {}", originalFilename, e.getMessage());
            throw new RuntimeException("Échec du téléversement du fichier.", e);
        }
    }






    public String getPresignedUrl(String storagePath) throws Exception {
        try {
            return minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(bucketName)
                            .object(storagePath)
                            .expiry(5, java.util.concurrent.TimeUnit.MINUTES) // URL valide 5 minutes
                            .build()
            );
        } catch (Exception e) {
            logger.error("Impossible de générer l'URL signée pour le fichier '{}': {}", storagePath, e.getMessage());
            throw new RuntimeException("Impossible de générer l'URL de téléchargement.", e);
        }
    }
}
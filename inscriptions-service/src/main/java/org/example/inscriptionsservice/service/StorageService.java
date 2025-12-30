package org.example.inscriptionsservice.service;


import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import org.springframework.beans.factory.annotation.Value;
import org.example.inscriptionsservice.enums.DocumentType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;


@Service
public class StorageService {
    private final
    MinioClient minioClient;
    private final String bucketName;
    public StorageService(@Value("${minio.endpoint}") String endpoint, @Value("${minio.access-key}") String accessKey, @Value("${minio.secret-key}") String secretKey, @Value("${minio.bucket-name}") String bucketName) throws Exception {
        this.minioClient = MinioClient.builder().endpoint(endpoint).credentials(accessKey, secretKey).build();
        this.bucketName = bucketName;
        boolean found = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if (!found) { minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build()); }
    }
    public String uploadFile(MultipartFile file, Long inscriptionId, DocumentType documentType) throws Exception {
        if (!documentType.isMimeTypeAllowed(file.getContentType())) {
            throw new IllegalArgumentException("Format de fichier non autorisé pour " + documentType);
        }
        String originalFilename = file.getOriginalFilename();
        String uniqueFileName = String.format("inscriptions/%d/%s-%s", inscriptionId, UUID.randomUUID(), originalFilename);
        minioClient.putObject(PutObjectArgs.builder().bucket(bucketName).object(uniqueFileName).stream(file.getInputStream(), file.getSize(), -1).contentType(file.getContentType()).build());
        return uniqueFileName;
    }
}
package com.adz.adzimpression.service.cdn;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ObjectCannedACL;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.core.sync.RequestBody;

import java.util.Base64;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class Cdn77StorageService {

    private final S3Client s3Client;
    private final Cdn77Properties properties;


    public String uploadBase64File(String base64File, String folder, String extension) {
        byte[] fileBytes = Base64.getDecoder().decode(base64File);

        String fileName = folder + "/" + UUID.randomUUID() + "." + extension;

        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(properties.getBucket())
                .key(fileName)
                .acl(ObjectCannedACL.PUBLIC_READ)
                .contentType("application/octet-stream")
                .build();

        s3Client.putObject(request, RequestBody.fromBytes(fileBytes));

        return properties.getPublicUrl() + "/" + fileName;
    }
}
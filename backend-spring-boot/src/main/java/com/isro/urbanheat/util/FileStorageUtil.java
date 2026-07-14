package com.isro.urbanheat.util;

import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.http.Method;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.concurrent.TimeUnit;

/**
 * Wraps MinIO operations used across Heatmap, Report, and Simulation services:
 * uploading generated GeoTIFFs/PDFs and creating time-limited presigned download URLs.
 */
@Component
@RequiredArgsConstructor
public class FileStorageUtil {

    private final MinioClient minioClient;

    @Value("${minio.bucket-name}")
    private String bucketName;

    public String uploadFile(String objectPath, InputStream stream, long size, String contentType) {
        try {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectPath)
                            .stream(stream, size, -1)
                            .contentType(contentType)
                            .build()
            );
            return objectPath;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to upload file to MinIO: " + objectPath, e);
        }
    }

    public String uploadMultipartFile(String objectPath, MultipartFile file) {
        try (InputStream is = file.getInputStream()) {
            return uploadFile(objectPath, is, file.getSize(), file.getContentType());
        } catch (Exception e) {
            throw new IllegalStateException("Failed to upload multipart file: " + objectPath, e);
        }
    }

    public String getPresignedUrl(String objectPath) {
        try {
            return minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket(bucketName)
                            .object(objectPath)
                            .expiry(1, TimeUnit.HOURS)
                            .build()
            );
        } catch (Exception e) {
            throw new IllegalStateException("Failed to generate presigned URL: " + objectPath, e);
        }
    }
}
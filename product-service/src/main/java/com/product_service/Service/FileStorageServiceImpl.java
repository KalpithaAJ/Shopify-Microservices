package com.product_service.Service;

import com.product_service.entity.Brand;
import com.product_service.entity.Images;
import com.product_service.repository.BrandRepository;
import com.product_service.repository.ImagesRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ObjectCannedACL;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final S3Client s3Client;
    private final ImagesRepository imagesRepository;
    private final BrandRepository brandRepository; // Added Dependency

    @Value("${aws.s3.bucketName}")
    private String bucketName;

    @Value("${aws.region}")
    private String region;

    // Constructor Injection
    public FileStorageServiceImpl(S3Client s3Client,
                                  ImagesRepository imagesRepository,
                                  BrandRepository brandRepository) {
        this.s3Client = s3Client;
        this.imagesRepository = imagesRepository;
        this.brandRepository = brandRepository;
    }

    @Override
    public String uploadFile(MultipartFile file) {
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        try {
            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(fileName)
                    .contentType(file.getContentType())
                    .acl(ObjectCannedACL.PUBLIC_READ)
                    .build();

            s3Client.putObject(putObjectRequest,
                    RequestBody.fromInputStream(file.getInputStream(), file.getSize()));

            return String.format("https://%s.s3.%s.amazonaws.com/%s", bucketName, region, fileName);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file to S3", e);
        }
    }

    // Programmatic Transaction logic to bind Brand relationships
    @Transactional
    public List<String> uploadMultipleFilesForBrand(Integer brandId, MultipartFile[] files) {
        List<String> uploadedUrls = new ArrayList<>();

        // 1. Validate parent entity presence first (Fail Fast)
        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(() -> new RuntimeException("Brand not found with ID: " + brandId));

        if (files == null || files.length == 0) {
            return uploadedUrls;
        }

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                // A. Upload binary content to AWS S3
                String fileUrl = this.uploadFile(file);
                uploadedUrls.add(fileUrl);

                // B. Map relationship and save to database
                Images dbImage = new Images();
                dbImage.setUrl(fileUrl);
                dbImage.setBrand(brand); // This sets the foreign key field 'brand_id' in your table!

                imagesRepository.save(dbImage);
            }
        }
        return uploadedUrls;
    }

    // Keep this method to satisfy the base interface requirement if necessary
    @Override
    public List<String> uploadMultipleFiles(MultipartFile[] files) {
        throw new UnsupportedOperationException("Use uploadMultipleFilesForBrand instead to maintain relational data integrity.");
    }
}
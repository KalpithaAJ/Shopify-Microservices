package com.product_service.Service;

import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface FileStorageService {
    String uploadFile(MultipartFile file);
    List<String> uploadMultipleFiles(MultipartFile[] files);

    // Add the new method signature here
    List<String> uploadMultipleFilesForBrand(Integer brandId, MultipartFile[] files);
}
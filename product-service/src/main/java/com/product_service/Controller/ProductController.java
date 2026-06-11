package com.product_service.Controller;

import com.product_service.Dto.ApiResponse;
import com.product_service.Dto.CategoryDto;
import com.product_service.Dto.ProductDto;
import com.product_service.Service.CategoryService;
import com.product_service.Service.FileStorageService;
import com.product_service.Service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("api/v1/Products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final CategoryService categoryService;
    private final ProductService productService;
    private final FileStorageService fileStorageService;

    // Constructor Injection handling all 3 core dependencies
    public ProductController(CategoryService categoryService,
                             ProductService productService,
                             FileStorageService fileStorageService) {
        this.categoryService = categoryService;
        this.productService = productService;
        this.fileStorageService = fileStorageService;
    }

    // --- 1. Endpoint: List Categories ---
    @GetMapping("/list/categories")
    public ResponseEntity<ApiResponse<List<CategoryDto>>> getCategories() {
        List<CategoryDto> categoriesDto = categoryService.findAll();
        ApiResponse<List<CategoryDto>> response = new ApiResponse<>();

        if (categoriesDto != null && !categoriesDto.isEmpty()) {
            response.setMessage("All categories data fetched");
            response.setStatus(HttpStatus.OK.value());
            response.setData(categoriesDto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setMessage("No categories found");
            response.setStatus(HttpStatus.NOT_FOUND.value());
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    // --- 2. Endpoint: Search Products ---
    @GetMapping("/list/search")
    public ResponseEntity<ApiResponse<List<ProductDto>>> searchProducts(@RequestParam("query") String keyword) {
        List<ProductDto> productDtos = productService.searchProducts(keyword);
        ApiResponse<List<ProductDto>> response = new ApiResponse<>();

        if (productDtos != null && !productDtos.isEmpty()) {
            response.setMessage("All data fetched");
            response.setStatus(HttpStatus.OK.value());
            response.setData(productDtos);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.setMessage("No products matching '" + keyword + "' found");
            response.setStatus(HttpStatus.NOT_FOUND.value());
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/upload/multiple")
    public ResponseEntity<ApiResponse<List<String>>> uploadMultipleImages(
            @RequestParam("brandId") Integer brandId,
            @RequestParam("files") MultipartFile[] files) {

        ApiResponse<List<String>> response = new ApiResponse<>();

        // 1. Base Validations
        if (brandId == null) {
            response.setMessage("Brand ID is required");
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        if (files == null || files.length == 0) {
            response.setMessage("Please select at least one file to upload");
            response.setStatus(HttpStatus.BAD_REQUEST.value());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        // 2. Invoke the orchestrated storage and persistence mapping method
        List<String> fileUrls = fileStorageService.uploadMultipleFilesForBrand(brandId, files);

        response.setMessage("All images uploaded successfully to AWS S3 and mapped to Brand ID: " + brandId);
        response.setStatus(HttpStatus.OK.value());
        response.setData(fileUrls);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
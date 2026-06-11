package com.product_service.FileStorageTest;

import com.product_service.Service.FileStorageServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
class FileStorageServiceImplTest {

    @Mock
    private S3Client s3Client;

    @InjectMocks
    private FileStorageServiceImpl fileStorageService;

    @BeforeEach
    void setUp() {
        // Manually inject the @Value properties into our service instance since Spring Context isn't loading
        ReflectionTestUtils.setField(fileStorageService, "bucketName", "sopifybucket");
        ReflectionTestUtils.setField(fileStorageService, "region", "ap-south-1");
    }

    @Test
    void uploadMultipleFiles_Success() {
        // 1. Arrange: Create mock multipart images
        MockMultipartFile file1 = new MockMultipartFile("files", "image1.jpg", "image/jpeg", "image-binary-data".getBytes());
        MockMultipartFile file2 = new MockMultipartFile("files", "image2.png", "image/png", "image-binary-data-2".getBytes());
        MultipartFile[] filesArray = new MultipartFile[]{file1, file2};

        // Mock the return response from the AWS S3 client putObject engine call
        Mockito.when(s3Client.putObject(any(PutObjectRequest.class), any(RequestBody.class)))
                .thenReturn(PutObjectResponse.builder().build());

        // 2. Act: Call the multiple upload service method
        List<String> urls = fileStorageService.uploadMultipleFiles(filesArray);

        // 3. Assert: Verify the list contains correct paths and S3 client was invoked twice
        assertNotNull(urls);
        assertEquals(2, urls.size());

        // Asserting using bucket context name
        assertTrue(urls.get(0).contains("sopifybucket"));
        assertTrue(urls.get(1).contains("sopifybucket"));

        // Safe Assertions: Verify extensions to ensure UUID mutations don't crash your test validation
        assertTrue(urls.get(0).contains(".jpg"));
        assertTrue(urls.get(1).contains(".png"));

        // Verify the client execution counts match perfectly
        Mockito.verify(s3Client, Mockito.times(2)).putObject(any(PutObjectRequest.class), any(RequestBody.class));
    }
}
package com.product_service.Controller;

import com.product_service.Dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Handles File Size Limits (Triggered if files exceed application.properties thresholds)
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<ApiResponse<Void>> handleMaxSizeException(MaxUploadSizeExceededException exc) {
        ApiResponse<Void> response = new ApiResponse<>();
        response.setMessage("Upload failed: One or more files exceed the maximum allowed size limit!");
        response.setStatus(HttpStatus.PAYLOAD_TOO_LARGE.value());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.PAYLOAD_TOO_LARGE);
    }

    // 2. Handles Missing Parameters (e.g., calling /list/search without providing the '?query=' string)
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiResponse<Void>> handleMissingParamException(MissingServletRequestParameterException exc) {
        ApiResponse<Void> response = new ApiResponse<>();
        response.setMessage("Required request parameter is missing: " + exc.getParameterName());
        response.setStatus(HttpStatus.BAD_REQUEST.value());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // 3. Central Catch-All Fallback Handler (Catches AWS S3 connection failures, DB errors, NullPointers, etc.)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(Exception exc) {
        ApiResponse<Void> response = new ApiResponse<>();
        response.setMessage("An unexpected processing error occurred: " + exc.getMessage());
        response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // 4. Handles invalid media types across the app
    @ExceptionHandler(org.springframework.web.HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ApiResponse<Void>> handleMediaTypeNotSupported(org.springframework.web.HttpMediaTypeNotSupportedException exc) {
        ApiResponse<Void> response = new ApiResponse<>();
        response.setMessage("Media type not supported. Please upload valid image assets only.");
        response.setStatus(HttpStatus.UNSUPPORTED_MEDIA_TYPE.value());
        response.setData(null);

        return new ResponseEntity<>(response, HttpStatus.UNSUPPORTED_MEDIA_TYPE);
    }
}
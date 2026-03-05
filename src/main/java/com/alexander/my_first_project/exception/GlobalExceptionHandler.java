package com.alexander.my_first_project.exception;

import com.alexander.my_first_project.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice 
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            errors.put(error.getField(), error.getDefaultMessage()));

        ApiResponse<Map<String, String>> response = ApiResponse.<Map<String, String>>builder()
            .success(false)
            .message("Validasyon Hatası")
            .data(errors) 
            .timestamp(LocalDateTime.now()) 
            .build();
    
        return ResponseEntity.badRequest().body(response);
    }

    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleGeneralExceptions(Exception ex) {
        
        
        ApiResponse<String> response = ApiResponse.<String>builder()
            .success(false)
            .message("Sistemde beklenmedik bir hata oluştu.")
            .data(ex.getMessage()) 
            .timestamp(LocalDateTime.now()) 
            .build();
        
        return ResponseEntity.internalServerError().body(response);
    }


   
    @SuppressWarnings("null")
    @ExceptionHandler(TransactionSystemException.class)
    public ResponseEntity<ApiResponse<String>> handleJPAValidationException(TransactionSystemException ex) {
         ApiResponse<String> response = ApiResponse.<String>builder()
            .success(false)
            .message("Veritabanı Kayıt Hatası: Bilgiler kurallara uymuyor.")
            .data(ex.getRootCause().getMessage()) 
            .timestamp(LocalDateTime.now())
            .build();
        return ResponseEntity.badRequest().body(response);
    }


    // Belirli bir abone bulunamadığında
    @ExceptionHandler(jakarta.persistence.EntityNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleNotFoundException(jakarta.persistence.EntityNotFoundException ex) {
        ApiResponse<String> response = ApiResponse.<String>builder()
            .success(false)
            .message("Aranan kayıt bulunamadı.")
            .data(ex.getMessage())
            .timestamp(LocalDateTime.now())
            .build();
        return ResponseEntity.status(org.springframework.http.HttpStatus.NOT_FOUND).body(response);
    }
    
}
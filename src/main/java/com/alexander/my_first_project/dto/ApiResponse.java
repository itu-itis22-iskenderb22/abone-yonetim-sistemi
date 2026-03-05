package com.alexander.my_first_project.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    private boolean success;   // İşlem başarılı mı?
    private String message;    // Kullanıcıya mesaj
    private T data;            // Asıl veri (Abone listesi vb.)
    private LocalDateTime timestamp; // İşlem zamanı

    // Başarılı işlemler için yardımcı metot
    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // Hatalı işlemler için yardımcı metot
    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
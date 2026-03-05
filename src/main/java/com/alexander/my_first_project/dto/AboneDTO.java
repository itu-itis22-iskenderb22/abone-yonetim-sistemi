package com.alexander.my_first_project.dto;

import jakarta.validation.constraints.*; 
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AboneDTO {
    
    private Long id;

    @NotBlank(message = "Ad alanı boş bırakılamaz")
    @Size(min = 2, max = 50, message = "Ad en az 2, en fazla 50 karakter olmalıdır")
    private String ad;

    @NotBlank(message = "E-posta alanı boş bırakılamaz")
    @Email(message = "Lütfen geçerli bir e-posta formatı giriniz")
    private String email;

    @NotBlank(message = "Paket seçimi zorunludur")
    private String paket;
}

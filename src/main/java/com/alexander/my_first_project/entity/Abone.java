package com.alexander.my_first_project.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*; 

@Entity
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder
public class Abone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "İsim alanı boş bırakılamaz")
    @Size(min = 2, message = "İsim en az 2 karakter olmalıdır")
    private String ad;

    @Email(message = "Lütfen geçerli bir e-posta adresi giriniz")
    @NotBlank(message = "E-posta alanı zorunludur")
    private String email;

    @NotBlank(message = "Paket seçimi yapmalısınız")
    private String paket;
    

}

package com.alexander.my_first_project.config;

import com.alexander.my_first_project.entity.User;
import com.alexander.my_first_project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @SuppressWarnings("null")
    @Override
    public void run(String... args) throws Exception {
        // Eğer veritabanında hiç kullanıcı yoksa bir tane oluştur
        if (userRepository.count() == 0) {
            User admin = User.builder()
                    .username("busra")
                    .password(passwordEncoder.encode("itu123")) 
                    .roles(Set.of("ADMIN"))
                    .build();
            
            userRepository.save(admin);
            System.out.println("Sistem: Varsayılan Admin kullanıcısı (busra) oluşturuldu.");
        }
    }
}

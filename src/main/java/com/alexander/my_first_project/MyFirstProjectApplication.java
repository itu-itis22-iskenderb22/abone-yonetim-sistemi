package com.alexander.my_first_project;

import java.util.Objects;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.alexander.my_first_project.entity.Abone;
import com.alexander.my_first_project.repository.AboneRepository;

@CrossOrigin 
@RestController
@RequestMapping("/api")
@SpringBootApplication
public class MyFirstProjectApplication implements CommandLineRunner {

    private final AboneRepository aboneRepository;
    public MyFirstProjectApplication(AboneRepository  aboneRepository){
        this.aboneRepository = aboneRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(MyFirstProjectApplication.class, args);
    }

    @Override
    public void run(String... args) {
        if (aboneRepository.count() == 0) { 
            Abone abone1 = Abone.builder()
                .ad("Ahmet Yılmaz")
                .email("ahmet@mail.com")
                .paket("Platinyum")
                .build();
            Abone abone2 = Abone.builder()
                  .ad ("Ayşe Kaya")
                  .email("ayse@mail.com")
                  .paket("Faturalı 20 GB")
                  .build();
            aboneRepository.save(Objects.requireNonNull(abone1, "Abone1 cannot be null"));
            aboneRepository.save(Objects.requireNonNull(abone2, "Abone2 cannot be null"));
        }
    }

}



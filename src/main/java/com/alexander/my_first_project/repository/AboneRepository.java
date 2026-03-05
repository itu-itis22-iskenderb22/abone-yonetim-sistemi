package com.alexander.my_first_project.repository;

import com.alexander.my_first_project.entity.Abone;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface AboneRepository extends JpaRepository<Abone, Long> {
    
    List<Abone> findByPaket(String paket);

    List<Abone> findByPaketIgnoreCase(String paket);

}
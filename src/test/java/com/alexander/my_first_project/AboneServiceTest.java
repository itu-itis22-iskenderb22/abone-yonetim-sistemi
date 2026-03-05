package com.alexander.my_first_project;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.alexander.my_first_project.dto.AboneDTO;
import com.alexander.my_first_project.entity.Abone;
import com.alexander.my_first_project.repository.AboneRepository;
import com.alexander.my_first_project.service.AboneService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class AboneServiceTest {

    @Mock
    private AboneRepository aboneRepository; // Gerçek veritabanı yerine sahte (mock) repository

    @InjectMocks
    private AboneService aboneService; 

    private Abone testAbone;

    @BeforeEach
    void setUp() {
        // Her testten önce çalışacak hazırlık verisi
        testAbone = new Abone();
        testAbone.setId(1L);
        testAbone.setAd("Zeynep");
        testAbone.setPaket("Gold");
    }

    @Test
    void getAbonelerByPaket_ShouldReturnFilteredList() {
        
        when(aboneRepository.findByPaketIgnoreCase("Gold")).thenReturn(Arrays.asList(testAbone));

        List<AboneDTO> result = aboneService.getAbonelerByPaket("Gold");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Büşra", result.get(0).getAd());
        
        verify(aboneRepository, times(1)).findByPaketIgnoreCase("Gold");
    }
}
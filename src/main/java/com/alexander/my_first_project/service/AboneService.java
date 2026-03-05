package com.alexander.my_first_project.service;

import com.alexander.my_first_project.dto.AboneDTO;
import com.alexander.my_first_project.entity.Abone;
import com.alexander.my_first_project.repository.AboneRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service 
public class AboneService {

    private final AboneRepository aboneRepository;

    public AboneService(AboneRepository aboneRepository) {
        this.aboneRepository = aboneRepository;
    }
    
    public Page<AboneDTO> getAboneler(int page, int size) {
   
        Pageable pageable = PageRequest.of(page, size, Sort.by("ad").ascending());
            return aboneRepository.findAll(pageable)
                               .map(this::convertToDto);
    }   

    // 3. Yeni abone kaydeden ve null kontrolü yapan servis metodu
    @SuppressWarnings("null")
    public AboneDTO aboneKaydet(AboneDTO aboneDTO){
        Abone abone = Abone.builder()
            .ad(aboneDTO.getAd())
            .email(aboneDTO.getEmail())
            .paket(aboneDTO.getPaket())
            .build();
        Abone kaydedilenAbone = aboneRepository.save(abone);
        Objects.requireNonNull(kaydedilenAbone, "Abone kaydedilemedi!");
        return entityToDto(kaydedilenAbone);  

    }

    
    public List<AboneDTO> tumAboneleriGetirDTO(){
        return aboneRepository.findAll()
            .stream()
            .map(this::entityToDto)
            .collect(Collectors.toList());
    }
    

    public void aboneSil(Long id) {
        Objects.requireNonNull(id, "ID null olamaz");
        
        if (aboneRepository.existsById(id)){
            aboneRepository.deleteById(id);
        } else {
            throw new RuntimeException("ID bulunamadı, silme başarısız: " + id);
        }
    }
    //@SuppressWarnings("null") 
    public AboneDTO aboneGuncelle(Long id, AboneDTO yeniBilgiler){
        if (id == null) {
             throw new IllegalArgumentException("ID boş olamaz!");
        }
        
        return aboneRepository.findById(id).map(mevcutAbone-> {
            
            mevcutAbone.setAd(yeniBilgiler.getAd());
            mevcutAbone.setEmail(yeniBilgiler.getEmail());
            mevcutAbone.setPaket(yeniBilgiler.getPaket());
            Abone guncellenmiş = aboneRepository.save(mevcutAbone);
            return entityToDto(guncellenmiş);  // Convert to DTO here
        }).orElseThrow(() -> new RuntimeException("Güncellenecek abone bulunamadı! ID:" + id ));
    }

    // Paket ismine göre filtreleme
    public List<AboneDTO> getAbonelerByPaket(String paket) {
        return aboneRepository.findByPaketIgnoreCase(paket)
            .stream()
            .map(this::convertToDto)
            .toList(); 
    }

    // YARDIMCI METOT (Mapping - Dönüştürücü)

    private AboneDTO entityToDto(Abone abone){
        if(abone == null){
            return null;
        }
        return AboneDTO.builder()
                .id(abone.getId()) 
                .ad(abone.getAd())
                .email(abone.getEmail())
                .paket(abone.getPaket())
                .build();

    }

    private AboneDTO convertToDto(Abone abone) {
        return AboneDTO.builder()
            .id(abone.getId())
            .ad(abone.getAd())
            .email(abone.getEmail())
            .paket(abone.getPaket())
            .build();
    }

    // İsme göre içerik arama 
    public List<AboneDTO> searchAbonelerByName(String ad) {
        return aboneRepository.findByPaketIgnoreCase(ad)
            .stream()
            .map(this::convertToDto)
            .toList();
    }

}
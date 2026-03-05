package com.alexander.my_first_project.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.alexander.my_first_project.dto.AboneDTO;
import com.alexander.my_first_project.dto.ApiResponse;
import com.alexander.my_first_project.service.AboneService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Page;

@CrossOrigin // Frontend ile sorunsuz iletişim için 
@RestController
@RequestMapping("/api") // API adreslerini gruplama
public class HelloController {
    
    // 1. Dependency'yi 'final' ve 'Constructor Injection' ile ekleme
    private final AboneService aboneService;


    public HelloController(AboneService aboneService){
        this. aboneService = aboneService;
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hii! My first java project worked successfully";
    }

    @GetMapping("/merhaba")
    public String sayMerhaba(@RequestParam(defaultValue = "Dünya") String isim) {
        return "Merhaba " + isim + "!";
    } 

    @PostMapping("/abone-ekle")
    public ResponseEntity<ApiResponse<AboneDTO>> aboneEkle(@Valid @RequestBody AboneDTO aboneDTO) {
        
        AboneDTO kaydedilen = aboneService.aboneKaydet(aboneDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(kaydedilen, ("Abone başarıyla kaydedildi.")));
    }
    

    
    // 2. Veritabanındaki GERÇEK aboneleri listeleme
    @GetMapping("/aboneler")
    public ResponseEntity<Page<AboneDTO>> getAboneler(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {
    
        
        Page<AboneDTO> aboneler = aboneService.getAboneler(page, size);
        return ResponseEntity.ok(aboneler);
    }   


    // HelloController.java içine eklenecek "Delete" özelliği
    @DeleteMapping("/abone-sil/{id}") 
    public ResponseEntity<ApiResponse<Void>> aboneSil(@PathVariable Long id){
        aboneService.aboneSil(id);
        return ResponseEntity.ok(ApiResponse.success(null, "ID: " + id + " olan abone silindi."));
    }

    @PutMapping("/abone-guncelle/{id}")
    public ResponseEntity<AboneDTO> aboneGuncelle(@PathVariable Long id, @Valid @RequestBody AboneDTO yeniBilgiler){
        AboneDTO guncellenen = aboneService.aboneGuncelle((id), yeniBilgiler);
        return ResponseEntity.ok(guncellenen);
    }
    
    @GetMapping("/aboneler/filtrele")
    public List<AboneDTO> filtrele(@RequestParam String paket){
        return aboneService.getAbonelerByPaket(paket);
    }

    // Belirli bir paketteki aboneleri listeleme
    @GetMapping("/aboneler/paket")
    public ResponseEntity<List<AboneDTO>> getByPaket(@RequestParam String paket) {
         return ResponseEntity.ok(aboneService.getAbonelerByPaket(paket));
    }   

    // İsme göre arama yapma
    @GetMapping("/aboneler/ara")
    public ResponseEntity<List<AboneDTO>> searchByName(@RequestParam String ad) {
       return ResponseEntity.ok(aboneService.searchAbonelerByName(ad));
    }
}

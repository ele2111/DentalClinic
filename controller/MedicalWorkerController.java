// src/main/java/com/dentalclinic/controller/MedicalWorkerController.java
package com.dentalclinic.controller;

import com.dentalclinic.dto.MedicalWorkerDTO;
import com.dentalclinic.service.MedicalWorkerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-workers")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class MedicalWorkerController {
    
    private final MedicalWorkerService medicalWorkerService;
    
    @PostMapping
    public ResponseEntity<MedicalWorkerDTO> createMedicalWorker(
            @Valid @RequestBody MedicalWorkerDTO medicalWorkerDTO) {
        MedicalWorkerDTO created = medicalWorkerService.createMedicalWorker(medicalWorkerDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MedicalWorkerDTO> updateMedicalWorker(
            @PathVariable Long id,
            @Valid @RequestBody MedicalWorkerDTO medicalWorkerDTO) {
        MedicalWorkerDTO updated = medicalWorkerService.updateMedicalWorker(id, medicalWorkerDTO);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MedicalWorkerDTO> getMedicalWorkerById(@PathVariable Long id) {
        MedicalWorkerDTO medicalWorkerDTO = medicalWorkerService.getMedicalWorkerById(id);
        return ResponseEntity.ok(medicalWorkerDTO);
    }
    
    @GetMapping
    public ResponseEntity<List<MedicalWorkerDTO>> getAllMedicalWorkers() {
        List<MedicalWorkerDTO> medicalWorkers = medicalWorkerService.getAllMedicalWorkers();
        return ResponseEntity.ok(medicalWorkers);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<MedicalWorkerDTO>> getActiveMedicalWorkers() {
        List<MedicalWorkerDTO> medicalWorkers = medicalWorkerService.getActiveMedicalWorkers();
        return ResponseEntity.ok(medicalWorkers);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<MedicalWorkerDTO>> searchMedicalWorkers(@RequestParam String query) {
        List<MedicalWorkerDTO> medicalWorkers = medicalWorkerService.searchMedicalWorkers(query);
        return ResponseEntity.ok(medicalWorkers);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicalWorker(@PathVariable Long id) {
        medicalWorkerService.deleteMedicalWorker(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/toggle-active")
    public ResponseEntity<MedicalWorkerDTO> toggleActiveStatus(@PathVariable Long id) {
        MedicalWorkerDTO updated = medicalWorkerService.toggleActiveStatus(id);
        return ResponseEntity.ok(updated);
    }
}
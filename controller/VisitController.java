// src/main/java/com/dentalclinic/controller/VisitController.java
package com.dentalclinic.controller;

import com.dentalclinic.dto.VisitDTO;
import com.dentalclinic.service.VisitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/visits")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class VisitController {
    
    private final VisitService visitService;
    
    @PostMapping
    public ResponseEntity<VisitDTO> createVisit(@Valid @RequestBody VisitDTO visitDTO) {
        VisitDTO created = visitService.createVisit(visitDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<VisitDTO> updateVisit(
            @PathVariable Long id,
            @Valid @RequestBody VisitDTO visitDTO) {
        VisitDTO updated = visitService.updateVisit(id, visitDTO);
        return ResponseEntity.ok(updated);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<VisitDTO> getVisitById(@PathVariable Long id) {
        VisitDTO visitDTO = visitService.getVisitById(id);
        return ResponseEntity.ok(visitDTO);
    }
    
    @GetMapping
    public ResponseEntity<List<VisitDTO>> getAllVisits() {
        List<VisitDTO> visits = visitService.getAllVisits();
        return ResponseEntity.ok(visits);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<VisitDTO>> getPatientVisits(@PathVariable Long patientId) {
        List<VisitDTO> visits = visitService.getPatientVisits(patientId);
        return ResponseEntity.ok(visits);
    }
    
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<VisitDTO>> getDoctorVisits(@PathVariable Long doctorId) {
        List<VisitDTO> visits = visitService.getDoctorVisits(doctorId);
        return ResponseEntity.ok(visits);
    }
    
    @GetMapping("/schedule")
    public ResponseEntity<List<VisitDTO>> getVisitsInPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        List<VisitDTO> visits = visitService.getVisitsInPeriod(start, end);
        return ResponseEntity.ok(visits);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVisit(@PathVariable Long id) {
        visitService.deleteVisit(id);
        return ResponseEntity.noContent().build();
    }
}
// src/main/java/com/dentalclinic/service/MedicalWorkerService.java
package com.dentalclinic.service;

import com.dentalclinic.dto.MedicalWorkerDTO;
import com.dentalclinic.entity.MedicalWorker;
import com.dentalclinic.exception.ResourceNotFoundException;
import com.dentalclinic.repository.MedicalWorkerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MedicalWorkerService {
    
    private final MedicalWorkerRepository medicalWorkerRepository;
    
    public MedicalWorkerDTO createMedicalWorker(MedicalWorkerDTO dto) {
        MedicalWorker medicalWorker = convertToEntity(dto);
        MedicalWorker saved = medicalWorkerRepository.save(medicalWorker);
        return convertToDTO(saved);
    }
    
    public MedicalWorkerDTO updateMedicalWorker(Long id, MedicalWorkerDTO dto) {
        MedicalWorker existing = medicalWorkerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Медработник не найден с id: " + id));
        
        updateEntityFromDTO(existing, dto);
        MedicalWorker updated = medicalWorkerRepository.save(existing);
        return convertToDTO(updated);
    }
    
    @Transactional(readOnly = true)
    public MedicalWorkerDTO getMedicalWorkerById(Long id) {
        MedicalWorker medicalWorker = medicalWorkerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Медработник не найден с id: " + id));
        return convertToDTO(medicalWorker);
    }
    
    @Transactional(readOnly = true)
    public List<MedicalWorkerDTO> getAllMedicalWorkers() {
        return medicalWorkerRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<MedicalWorkerDTO> getActiveMedicalWorkers() {
        return medicalWorkerRepository.findByActiveTrueOrderByLastNameAscFirstNameAsc()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<MedicalWorkerDTO> searchMedicalWorkers(String searchTerm) {
        return medicalWorkerRepository.searchMedicalWorkers(searchTerm)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public void deleteMedicalWorker(Long id) {
        if (!medicalWorkerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Медработник не найден с id: " + id);
        }
        medicalWorkerRepository.deleteById(id);
    }
    
    public MedicalWorkerDTO toggleActiveStatus(Long id) {
        MedicalWorker medicalWorker = medicalWorkerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Медработник не найден с id: " + id));
        
        medicalWorker.setActive(!medicalWorker.isActive());
        MedicalWorker updated = medicalWorkerRepository.save(medicalWorker);
        return convertToDTO(updated);
    }
    
    private MedicalWorker convertToEntity(MedicalWorkerDTO dto) {
        return MedicalWorker.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .middleName(dto.getMiddleName())
                .position(dto.getPosition())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .active(dto.isActive())
                .build();
    }
    
    private MedicalWorkerDTO convertToDTO(MedicalWorker medicalWorker) {
        return MedicalWorkerDTO.builder()
                .id(medicalWorker.getId())
                .firstName(medicalWorker.getFirstName())
                .lastName(medicalWorker.getLastName())
                .middleName(medicalWorker.getMiddleName())
                .position(medicalWorker.getPosition())
                .phone(medicalWorker.getPhone())
                .email(medicalWorker.getEmail())
                .active(medicalWorker.isActive())
                .build();
    }
    
    private void updateEntityFromDTO(MedicalWorker medicalWorker, MedicalWorkerDTO dto) {
        medicalWorker.setFirstName(dto.getFirstName());
        medicalWorker.setLastName(dto.getLastName());
        medicalWorker.setMiddleName(dto.getMiddleName());
        medicalWorker.setPosition(dto.getPosition());
        medicalWorker.setPhone(dto.getPhone());
        medicalWorker.setEmail(dto.getEmail());
        medicalWorker.setActive(dto.isActive());
    }
}
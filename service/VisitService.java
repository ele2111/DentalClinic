// src/main/java/com/dentalclinic/service/VisitService.java
package com.dentalclinic.service;

import com.dentalclinic.dto.VisitDTO;
import com.dentalclinic.entity.Patient;
import com.dentalclinic.entity.MedicalWorker;
import com.dentalclinic.entity.Visit;
import com.dentalclinic.exception.ResourceNotFoundException;
import com.dentalclinic.repository.PatientRepository;
import com.dentalclinic.repository.MedicalWorkerRepository;
import com.dentalclinic.repository.VisitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class VisitService {
    
    private final VisitRepository visitRepository;
    private final PatientRepository patientRepository;
    private final MedicalWorkerRepository medicalWorkerRepository;
    
    public VisitDTO createVisit(VisitDTO dto) {
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Пациент не найден с id: " + dto.getPatientId()));
        
        MedicalWorker doctor = medicalWorkerRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Врач не найден с id: " + dto.getDoctorId()));
        
        Visit visit = convertToEntity(dto, patient, doctor);
        Visit saved = visitRepository.save(visit);
        return convertToDTO(saved);
    }
    
    public VisitDTO updateVisit(Long id, VisitDTO dto) {
        Visit existingVisit = visitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Визит не найден с id: " + id));
        
        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Пациент не найден с id: " + dto.getPatientId()));
        
        MedicalWorker doctor = medicalWorkerRepository.findById(dto.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Врач не найден с id: " + dto.getDoctorId()));
        
        updateEntityFromDTO(existingVisit, dto, patient, doctor);
        Visit updated = visitRepository.save(existingVisit);
        return convertToDTO(updated);
    }
    
    @Transactional(readOnly = true)
    public VisitDTO getVisitById(Long id) {
        Visit visit = visitRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Визит не найден с id: " + id));
        return convertToDTO(visit);
    }
    
    @Transactional(readOnly = true)
    public List<VisitDTO> getAllVisits() {
        return visitRepository.findAllByOrderByVisitDateTimeDesc()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<VisitDTO> getPatientVisits(Long patientId) {
        return visitRepository.findByPatientIdOrderByVisitDateTimeDesc(patientId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<VisitDTO> getDoctorVisits(Long doctorId) {
        return visitRepository.findByDoctorIdOrderByVisitDateTimeDesc(doctorId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<VisitDTO> getVisitsInPeriod(LocalDateTime start, LocalDateTime end) {
        return visitRepository.findByVisitDateTimeBetweenOrderByVisitDateTimeAsc(start, end)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public void deleteVisit(Long id) {
        if (!visitRepository.existsById(id)) {
            throw new ResourceNotFoundException("Визит не найден с id: " + id);
        }
        visitRepository.deleteById(id);
    }
    
    private Visit convertToEntity(VisitDTO dto, Patient patient, MedicalWorker doctor) {
        return Visit.builder()
                .patient(patient)
                .doctor(doctor)
                .visitDateTime(dto.getVisitDateTime())
                .durationMinutes(dto.getDurationMinutes())
                .visitType(dto.getVisitType())
                .diagnosis(dto.getDiagnosis())
                .treatment(dto.getTreatment())
                .notes(dto.getNotes())
                .build();
    }
    
    private VisitDTO convertToDTO(Visit visit) {
        return VisitDTO.builder()
                .id(visit.getId())
                .patientId(visit.getPatient().getId())
                .patientFullName(visit.getPatient().getFullName())
                .doctorId(visit.getDoctor().getId())
                .doctorFullName(visit.getDoctor().getFullName())
                .visitDateTime(visit.getVisitDateTime())
                .durationMinutes(visit.getDurationMinutes())
                .visitType(visit.getVisitType())
                .diagnosis(visit.getDiagnosis())
                .treatment(visit.getTreatment())
                .notes(visit.getNotes())
                .createdAt(visit.getCreatedAt())
                .build();
    }
    
    private void updateEntityFromDTO(Visit visit, VisitDTO dto, Patient patient, MedicalWorker doctor) {
        visit.setPatient(patient);
        visit.setDoctor(doctor);
        visit.setVisitDateTime(dto.getVisitDateTime());
        visit.setDurationMinutes(dto.getDurationMinutes());
        visit.setVisitType(dto.getVisitType());
        visit.setDiagnosis(dto.getDiagnosis());
        visit.setTreatment(dto.getTreatment());
        visit.setNotes(dto.getNotes());
    }
}
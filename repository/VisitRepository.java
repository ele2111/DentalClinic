// src/main/java/com/dentalclinic/repository/VisitRepository.java
package com.dentalclinic.repository;

import com.dentalclinic.entity.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Long> {
    
    List<Visit> findByPatientIdOrderByVisitDateTimeDesc(Long patientId);
    
    List<Visit> findByDoctorIdOrderByVisitDateTimeDesc(Long doctorId);
    
    List<Visit> findByVisitDateTimeBetweenOrderByVisitDateTimeAsc(
            LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT v FROM Visit v WHERE " +
           "v.patient.id = :patientId AND " +
           "v.visitDateTime BETWEEN :start AND :end " +
           "ORDER BY v.visitDateTime ASC")
    List<Visit> findPatientVisitsInPeriod(
            @Param("patientId") Long patientId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);
    
    @Query("SELECT v FROM Visit v WHERE " +
           "v.doctor.id = :doctorId AND " +
           "v.visitDateTime BETWEEN :start AND :end " +
           "ORDER BY v.visitDateTime ASC")
    List<Visit> findDoctorVisitsInPeriod(
            @Param("doctorId") Long doctorId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end);
    
    List<Visit> findAllByOrderByVisitDateTimeDesc();
}
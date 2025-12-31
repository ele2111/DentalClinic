// src/main/java/com/dentalclinic/repository/MedicalWorkerRepository.java
package com.dentalclinic.repository;

import com.dentalclinic.entity.MedicalWorker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MedicalWorkerRepository extends JpaRepository<MedicalWorker, Long> {
    
    Optional<MedicalWorker> findByEmail(String email);
    
    Optional<MedicalWorker> findByPhone(String phone);
    
    List<MedicalWorker> findByActiveTrueOrderByLastNameAscFirstNameAsc();
    
    @Query("SELECT mw FROM MedicalWorker mw WHERE " +
           "LOWER(mw.firstName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(mw.lastName) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(mw.position) LIKE LOWER(CONCAT('%', :search, '%'))")
    List<MedicalWorker> searchMedicalWorkers(@Param("search") String search);
}
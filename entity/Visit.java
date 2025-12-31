// src/main/java/com/dentalclinic/entity/Visit.java
package com.dentalclinic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "visits")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Visit {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private MedicalWorker doctor;
    
    @NotNull(message = "Дата и время визита обязательны")
    @Future(message = "Дата визита должна быть в будущем")
    @Column(nullable = false)
    private LocalDateTime visitDateTime;
    
    @NotNull(message = "Длительность визита обязательна")
    @Min(value = 15, message = "Минимальная длительность визита 15 минут")
    @Max(value = 480, message = "Максимальная длительность визита 480 минут")
    @Column(nullable = false)
    private Integer durationMinutes;
    
    @NotBlank(message = "Тип визита обязателен")
    @Size(max = 100, message = "Тип визита не должен превышать 100 символов")
    @Column(nullable = false)
    private String visitType;
    
    @Size(max = 1000, message = "Диагноз не должен превышать 1000 символов")
    private String diagnosis;
    
    @Size(max = 2000, message = "Лечение не должно превышать 2000 символов")
    private String treatment;
    
    @Size(max = 1000, message = "Примечание не должно превышать 1000 символов")
    private String notes;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
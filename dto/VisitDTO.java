// src/main/java/com/dentalclinic/dto/VisitDTO.java
package com.dentalclinic.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitDTO {
    private Long id;
    
    @NotNull(message = "ID пациента обязательно")
    private Long patientId;
    
    private String patientFullName;
    
    @NotNull(message = "ID врача обязательно")
    private Long doctorId;
    
    private String doctorFullName;
    
    @NotNull(message = "Дата и время визита обязательны")
    @Future(message = "Дата визита должна быть в будущем")
    private LocalDateTime visitDateTime;
    
    @NotNull(message = "Длительность визита обязательна")
    @Min(value = 15, message = "Минимальная длительность визита 15 минут")
    @Max(value = 480, message = "Максимальная длительность визита 480 минут")
    private Integer durationMinutes;
    
    @NotBlank(message = "Тип визита обязателен")
    @Size(max = 100, message = "Тип визита не должен превышать 100 символов")
    private String visitType;
    
    @Size(max = 1000, message = "Диагноз не должен превышать 1000 символов")
    private String diagnosis;
    
    @Size(max = 2000, message = "Лечение не должно превышать 2000 символов")
    private String treatment;
    
    @Size(max = 1000, message = "Примечание не должно превышать 1000 символов")
    private String notes;
    
    private LocalDateTime createdAt;
}
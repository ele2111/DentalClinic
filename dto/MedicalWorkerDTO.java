// src/main/java/com/dentalclinic/dto/MedicalWorkerDTO.java
package com.dentalclinic.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalWorkerDTO {
    private Long id;
    
    @NotBlank(message = "Имя обязательно")
    @Size(max = 100, message = "Имя не должно превышать 100 символов")
    private String firstName;
    
    @NotBlank(message = "Фамилия обязательна")
    @Size(max = 100, message = "Фамилия не должна превышать 100 символов")
    private String lastName;
    
    @Size(max = 100, message = "Отчество не должно превышать 100 символов")
    private String middleName;
    
    @NotBlank(message = "Должность обязательна")
    @Size(max = 100, message = "Должность не должна превышать 100 символов")
    private String position;
    
    @NotBlank(message = "Телефон обязателен")
    @Pattern(regexp = "\\d{10,15}", message = "Некорректный формат телефона")
    private String phone;
    
    @NotBlank(message = "Email обязателен")
    @Email(message = "Некорректный формат email")
    @Size(max = 100, message = "Email не должен превышать 100 символов")
    private String email;
    
    private boolean active;
    
    public String getFullName() {
        return lastName + " " + firstName + (middleName != null ? " " + middleName : "");
    }
}
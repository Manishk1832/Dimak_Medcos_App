package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PrescriptionResponseDto {
    private UUID prescriptionId;
    private String prescriptionUrl;
    private String status;
    private LocalDateTime createdAt;
}

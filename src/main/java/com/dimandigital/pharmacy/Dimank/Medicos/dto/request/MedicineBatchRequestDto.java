package com.dimandigital.pharmacy.Dimank.Medicos.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicineBatchRequestDto {
    private UUID medicineId;
    private String batchNumber;
    private Double mrpPrice;
    private Double sellingPrice;
    private Integer quantity;
    private LocalDateTime expiryDate;
}

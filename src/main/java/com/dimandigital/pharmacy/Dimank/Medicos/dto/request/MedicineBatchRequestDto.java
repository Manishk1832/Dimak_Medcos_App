package com.dimandigital.pharmacy.Dimank.Medicos.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicineBatchRequestDto {
    private String batchNumber;
    private Double mrpPrice;
    private Double sellingPrice;
    private Integer stock;
    private LocalDateTime expiryDate;
}

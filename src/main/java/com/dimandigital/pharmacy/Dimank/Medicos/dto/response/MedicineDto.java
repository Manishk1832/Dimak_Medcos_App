package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicineDto {
    private Long id;
    private String name;
    private String category;
    private Double price;
    private Integer stock;
    private LocalDate expiryDate;

}

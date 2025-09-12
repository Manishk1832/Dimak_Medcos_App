package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.Medicine;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Optional;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicineResponseDto {
    private String message;
    private Integer statusCode;
    private List<Medicine> data;

}

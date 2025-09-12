package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GlobalResponseDto {
    private String message;
    private Integer statusCode;
}

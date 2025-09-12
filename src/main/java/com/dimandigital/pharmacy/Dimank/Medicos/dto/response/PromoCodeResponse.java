package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.PromoCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PromoCodeResponse {
    private String message;
    private Integer statusCode;
    private List<PromoCode> data;
}



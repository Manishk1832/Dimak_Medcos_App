package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {
    private String message;
    private Integer statusCode;
    private Order data;
}



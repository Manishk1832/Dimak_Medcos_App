package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.Cart;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartViewResponse {
    private String message;
    private Integer statusCode;
    private Cart data;
}



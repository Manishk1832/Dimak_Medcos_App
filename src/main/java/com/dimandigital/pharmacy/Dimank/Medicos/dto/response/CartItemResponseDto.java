package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemResponseDto {
    private UUID cartItemId;
    private String medicineName;
    private int quantity;
    private double price;
}

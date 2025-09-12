package com.dimandigital.pharmacy.Dimank.Medicos.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PromoCodeValidateRequest {
    @NotBlank
    private String code;

    @NotNull
    @PositiveOrZero
    private Double cartTotal;
}



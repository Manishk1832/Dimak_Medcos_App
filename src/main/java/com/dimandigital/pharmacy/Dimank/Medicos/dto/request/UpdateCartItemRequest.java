package com.dimandigital.pharmacy.Dimank.Medicos.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateCartItemRequest {

    @NotNull
    private UUID userId;

    @NotNull
    private UUID medicineId;

    @NotNull
    @Min(0)
    private Integer quantity;
}



package com.dimandigital.pharmacy.Dimank.Medicos.dto.request;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.DiscountType;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PromoCodeCreateRequest {

    @NotBlank
    private String code;

    @NotNull
    private DiscountType discountType;

    @NotNull
    @Positive
    private Double discountValue;

    @PositiveOrZero
    private Double maxDiscountAmount;

    @NotNull
    private LocalDateTime validFrom;

    @NotNull
    private LocalDateTime validTo;

    @NotNull
    @Positive
    private Integer maxRedemptions;
}



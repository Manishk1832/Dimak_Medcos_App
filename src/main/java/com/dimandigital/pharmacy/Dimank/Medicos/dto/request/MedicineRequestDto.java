package com.dimandigital.pharmacy.Dimank.Medicos.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicineRequestDto {
    @NotBlank
    private String name;

    @NotBlank
    private String manufacturer;

    // Must be one of Category enum names (e.g., TABLET, SYRUP)
    @NotBlank
    private String category;

    private String description;

    private String dosage;

    @NotNull
    private Boolean isRxRequired;

    private String packSize;

    private MultipartFile medicineImage;

}

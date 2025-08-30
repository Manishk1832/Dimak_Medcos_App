package com.dimandigital.pharmacy.Dimank.Medicos.dto.request;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MedicineRequestDto {
    private String name;
    private String medicine_image_url;
    private String manufacturer;
    private String Category;
    private String description;
    private String dosage;
    private String packSize;
}

package com.dimandigital.pharmacy.Dimank.Medicos.dto.request;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.AddressType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressRequestDto {
    private String street;
    private String city;
    private String district;
    private String state;
    private String pinCode;
    private String landmark;
    private Double latitude;
    private Double longitude;
    private AddressType addressType;
}

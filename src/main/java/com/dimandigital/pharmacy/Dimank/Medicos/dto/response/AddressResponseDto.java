package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.Address;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.Medicine;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.AddressType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddressResponseDto {
    private String message;
    private Integer status;
   private Address address;
}

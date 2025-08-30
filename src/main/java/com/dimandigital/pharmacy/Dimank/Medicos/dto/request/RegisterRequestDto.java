package com.dimandigital.pharmacy.Dimank.Medicos.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestDto {
    private String name;
    private String mobileNumber;
    private String email;
    private String alternateNumber;
    private String password;
}

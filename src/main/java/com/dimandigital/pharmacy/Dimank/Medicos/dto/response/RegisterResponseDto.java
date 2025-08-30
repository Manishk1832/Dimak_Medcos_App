package com.dimandigital.pharmacy.Dimank.Medicos.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterResponseDto {
    private UUID userId;
    private String accessToken;
    private String refreshToken;
    private String message;
}

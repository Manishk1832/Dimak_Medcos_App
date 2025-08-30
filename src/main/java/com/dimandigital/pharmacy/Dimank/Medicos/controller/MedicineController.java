package com.dimandigital.pharmacy.Dimank.Medicos.controller;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.MedicineRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/medicine")
@RequiredArgsConstructor
public class MedicineController {
    private final MedicineService medicineService;

    @PostMapping(value = "/add_medicine",consumes = {"multipart/form-data"})
    public ResponseEntity<MedicineResponseDto> addMedicine(@RequestPart("medicine") MedicineRequestDto medicineRequestDto, @RequestPart("file")MultipartFile medicineImage) throws IOException {
        return ResponseEntity.ok(medicineService.addMedicine(medicineRequestDto,medicineImage));
    }
}

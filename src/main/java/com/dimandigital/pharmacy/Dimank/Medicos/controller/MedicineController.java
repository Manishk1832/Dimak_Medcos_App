package com.dimandigital.pharmacy.Dimank.Medicos.controller;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.MedicineBatchRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.MedicineRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.GlobalResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.Medicine;
import com.dimandigital.pharmacy.Dimank.Medicos.service.MedicineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;
import java.util.UUID;

@RestController
@RequestMapping("/medicine")
@Tag(name = "Medicine APIs", description = "APIs for Medicine Management")

@RequiredArgsConstructor
public class MedicineController {
    private final MedicineService medicineService;

    @PostMapping(value = "/add_medicine", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<MedicineResponseDto> addMedicine(
            @Valid @ModelAttribute MedicineRequestDto medicineRequestDto,
            @RequestPart(value = "file", required = false) MultipartFile medicineImage) throws IOException {
        if (medicineImage != null
                && (medicineRequestDto.getMedicineImage() == null || medicineRequestDto.getMedicineImage().isEmpty())) {
            medicineRequestDto.setMedicineImage(medicineImage);
        }
        return ResponseEntity.ok(medicineService.addMedicine(medicineRequestDto));
    }

    @PostMapping(value = "admin/add_batch")
    public ResponseEntity<GlobalResponseDto> addBatch(@RequestBody MedicineBatchRequestDto batchRequestDto) {
        return ResponseEntity.ok(medicineService.addMedicineBatch(batchRequestDto));
    }

    @GetMapping(value = "get_medicines")
    public ResponseEntity<MedicineResponseDto> getAllMedicines(
            @RequestParam(defaultValue = "0") Integer pageNumber,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        return ResponseEntity.ok(medicineService.getAllMedicine(pageNumber, pageSize));
    }

    @GetMapping(value = "admin/medicine/{id}")
    public ResponseEntity<MedicineResponseDto> getMedicineById(@PathVariable UUID id) {
        return ResponseEntity.ok(medicineService.getMedicine(id));
    }

    @PutMapping(value = "admin/medicine/{id}")
    public ResponseEntity<MedicineResponseDto> updateMedicine(@PathVariable UUID id, @RequestBody Medicine medicine) {
        return ResponseEntity.ok(medicineService.updateMedicine(id, medicine));
    }

    @PatchMapping(value = "admin/medicine/{id}")
    public ResponseEntity<MedicineResponseDto> updateMedicinePartially(@PathVariable UUID id,
            @RequestBody Medicine medicine) {
        return ResponseEntity.ok(medicineService.updateMedicinePartially(id, medicine));
    }

    @DeleteMapping(value = "admin/medicine/{id}")
    public ResponseEntity<MedicineResponseDto> deleteMedicine(@PathVariable UUID id) {
        return ResponseEntity.ok(medicineService.deleteMedicine(id));
    }

    @GetMapping(value = "/search")
    public MedicineResponseDto searchMedicine(@RequestParam String keyword) {
        return medicineService.searchMedicine(keyword);
    }

}

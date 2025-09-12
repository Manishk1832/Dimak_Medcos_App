package com.dimandigital.pharmacy.Dimank.Medicos.service;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.MedicineBatchRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.MedicineRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.GlobalResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.Medicine;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.MedicineBatch;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.MedicineBatchRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.Category;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.MedicineRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
public class MedicineService {

    private MedicineRepository medicineRepository;
    private MedicineBatchRepository batchRepository;
    private ModelMapper modelMapper;
    private CloudinaryService cloudinaryService;

    @Transactional
    public MedicineResponseDto addMedicine(MedicineRequestDto medicineRequestDto)
            throws IOException {
        log.info("Adding new Medicine: {}", medicineRequestDto);

        System.out.println("Received medicine data: " + medicineRequestDto);

        // Check for duplicates
        if (medicineRepository.existsByNameAndManufacturer(
                medicineRequestDto.getName(),
                medicineRequestDto.getManufacturer())) {
            throw new IllegalArgumentException("Medicine Already Exists");
        }

        String imageUrl = null;

        if (medicineRequestDto.getMedicineImage() != null
                && !medicineRequestDto.getMedicineImage().isEmpty()) {

            Map<String, Object> uploadResult = cloudinaryService.uploadFile(medicineRequestDto.getMedicineImage());
            imageUrl = (String) uploadResult.get("secure_url"); // Cloudinary returns https://... link
        }

        Medicine medicine = medicineRepository.save(
                Medicine.builder()
                        .name(medicineRequestDto.getName())
                        .manufacturer(medicineRequestDto.getManufacturer())
                        .description(medicineRequestDto.getDescription())
                        .dosage(medicineRequestDto.getDosage())
                        .medicineImageUrl(imageUrl)
                        .packSize(medicineRequestDto.getPackSize())
                        .isRxRequired(Boolean.TRUE.equals(medicineRequestDto.getIsRxRequired()))
                        .category(Category.valueOf(medicineRequestDto.getCategory().toUpperCase()))
                        .build());

        return new MedicineResponseDto("Medicine Add Successfully", 200, Collections.singletonList(medicine));

    }

    @Transactional
    public GlobalResponseDto addMedicineBatch(MedicineBatchRequestDto dto) {
        Medicine medicine = medicineRepository.findById(dto.getMedicineId())
                .orElseThrow(() -> new RuntimeException("Medicine not found"));

        MedicineBatch batch = MedicineBatch.builder()
                .batchNumber(dto.getBatchNumber())
                .mrpPrice(dto.getMrpPrice())
                .sellingPrice(dto.getSellingPrice())
                .quantity(dto.getQuantity())
                .expiryDate(dto.getExpiryDate())
                .medicine(medicine)
                .build();

        batchRepository.save(batch);

        return new GlobalResponseDto("Batch added Successfully", 200);
    }

    public MedicineResponseDto getAllMedicine(Integer pageNumber, Integer pageSize) {
        Page<Medicine> medicines = medicineRepository.findAll(PageRequest.of(pageNumber, pageSize));

        List<Medicine> medicineList = medicines.getContent();

        if (medicineList.isEmpty()) {
            return new MedicineResponseDto("No medicines found", 404, null);
        }

        return new MedicineResponseDto("Medicines retrieved successfully", 200, medicineList);
    }

    public MedicineResponseDto getMedicine(UUID medicineId) {
        Optional<Medicine> medicine = medicineRepository.findById(medicineId);

        if (medicine.isPresent()) {
            return new MedicineResponseDto(
                    "Medicine Found Successfully",
                    200,
                    Collections.singletonList(medicine.get()));
        } else {
            return new MedicineResponseDto("Medicine Not Found!", 404, null);
        }
    }

    public MedicineResponseDto updateMedicine(UUID medicineId, Medicine medicine) {
        Optional<Medicine> med = medicineRepository.findById(medicineId);
        if (med.isPresent()) {
            Medicine existingMedicine = med.get();
            existingMedicine.setName(medicine.getName());
            existingMedicine.setDescription(medicine.getDescription());
            existingMedicine.setPackSize(medicine.getPackSize());
            existingMedicine.setCategory(medicine.getCategory());
            existingMedicine.setDosage(medicine.getDosage());
            existingMedicine.setManufacturer(medicine.getManufacturer());
            existingMedicine.setRxRequired(medicine.isRxRequired());
            medicineRepository.save(existingMedicine);
            return new MedicineResponseDto("Medicine Updated Successfully!", 200, null);
        } else {
            return new MedicineResponseDto("Medicine Not Found", 404, null);
        }

    }

    public MedicineResponseDto updateMedicinePartially(UUID medicineId, Medicine medicine) {
        return medicineRepository.findById(medicineId).map(med -> {
            if (medicine.getName() != null)
                med.setName(medicine.getName());
            if (medicine.getDescription() != null)
                med.setDescription(medicine.getDescription());
            if (medicine.getPackSize() != null)
                med.setPackSize(medicine.getPackSize());
            if (medicine.getCategory() != null)
                med.setCategory(medicine.getCategory());
            if (medicine.getDosage() != null)
                med.setDosage(medicine.getDosage());
            if (medicine.getManufacturer() != null)
                med.setManufacturer(medicine.getManufacturer());
            med.setRxRequired(medicine.isRxRequired());

            medicineRepository.save(med);
            return new MedicineResponseDto("Medicine Updated Successfully", 200, null);
        }).orElseGet(() -> new MedicineResponseDto("Medicine Not Found", 404, null));
    }

    public MedicineResponseDto deleteMedicine(UUID medicineId) {
        if (medicineRepository.existsById(medicineId)) {
            medicineRepository.deleteById(medicineId);
            return new MedicineResponseDto("Medicine deleted Successfully", 200, null);
        } else {
            return new MedicineResponseDto("Medicine Not Found", 404, null);
        }
    }

    public MedicineResponseDto searchMedicine(String keyword) {
        List<Medicine> medicines = medicineRepository.searchByNameOrCategory(keyword);

        if (medicines.isEmpty()) {
            return new MedicineResponseDto("Medicine Not Found!", 200, null);
        }

        return new MedicineResponseDto("Medicine Found Successfully", 200, medicines);

    }

}

package com.dimandigital.pharmacy.Dimank.Medicos.service;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.MedicineBatchRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.MedicineRequestDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.GlobalResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.Medicine;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.MedicineBatch;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.Category;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.MedicineRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
import java.util.Optional;

@Service
@Slf4j
@AllArgsConstructor
public class MedicineService {

    private MedicineRepository medicineRepository;
    private CloudinaryService cloudinaryService;


    public MedicineResponseDto addMedicine(MedicineRequestDto medicineRequestDto, MultipartFile medicineImage) throws IOException  {
        log.info("Adding new Medicine: {}",medicineRequestDto);

        Optional<Medicine> medicine = medicineRepository.findByNameAndManufacturer(medicineRequestDto.getName(),medicineRequestDto.getManufacturer(),medicineRequestDto.getDosage());
        if(medicine.isPresent()){
            throw new IllegalArgumentException("Medicine Already Exist");
        }

        //upload image on cloudinary
        Map uploadUrl = cloudinaryService.uploadFile(medicineImage);
        String imageUrl = (String) uploadUrl.get("secure_url");

        medicine = Optional.of(medicineRepository.save(
                Medicine.builder()
                        .name(medicineRequestDto.getName())
                        .manufacturer(medicineRequestDto.getManufacturer())
                        .description(medicineRequestDto.getDescription())
                        .dosage(medicineRequestDto.getDosage())
                        .medicineImageUrl(imageUrl)
                        .packSize(medicineRequestDto.getPackSize())
                        .category(Category.valueOf(medicineRequestDto.getCategory()))
                        .build()
        ));

    return new MedicineResponseDto("Medicine Add Successfully","200");



    }

    public GlobalResponseDto addMedicineBatch(MedicineBatchRequestDto medicineBatchRequestDto){
        return  null;
    }

}

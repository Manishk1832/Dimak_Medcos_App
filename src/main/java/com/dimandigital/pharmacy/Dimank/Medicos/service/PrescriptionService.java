package com.dimandigital.pharmacy.Dimank.Medicos.service;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.GlobalResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.PrescriptionResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.Prescription;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.User;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.CartItemRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.MedicineRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.PrescriptionRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PrescriptionService {
    private final PrescriptionRepository prescriptionRepository;
    private final CartItemRepository cartItemRepository;
    private final MedicineRepository medicineRepository;
    private final CloudinaryService cloudinaryService;
    private final UserRepository userRepository;


    public GlobalResponseDto uploadPrescription(MultipartFile file) throws IOException {
        Map uploadedPrescription = cloudinaryService.uploadFile(file);
        String fileUrl =  (String) uploadedPrescription.get("secure_url");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName(); // assuming username = email
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Prescription prescription = new Prescription();
        prescription.setPrescriptionUrl(fileUrl);
        prescription.setUser(user);
        prescriptionRepository.save(prescription);
        return new GlobalResponseDto("Prescription Uploaded Successfully",200);

    }

    public List<PrescriptionResponseDto> getUsersPrescriptions(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user  = userRepository.findByEmail(username).orElseThrow(()->new RuntimeException("User Not Found"));
        List<Prescription> prescriptions = prescriptionRepository.findByUser(user);

        return  prescriptions.stream().map(p ->new PrescriptionResponseDto(
                p.getPrescriptionId(),
                p.getPrescriptionUrl(),
                p.getStatus().name(),
                p.getCreatedAt()
        ))
                .toList();

    }
}

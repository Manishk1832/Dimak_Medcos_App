package com.dimandigital.pharmacy.Dimank.Medicos.controller;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.PromoCodeCreateRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.PromoCodeValidateRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.PromoCodeResponse;
import com.dimandigital.pharmacy.Dimank.Medicos.service.PromoCodeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/promocode")
@RequiredArgsConstructor
@Tag(name = "Promo Code APIs")
public class PromoCodeController {

    private final PromoCodeService promoCodeService;

    @PostMapping
    public ResponseEntity<PromoCodeResponse> create(@Valid @RequestBody PromoCodeCreateRequest request) {
        return ResponseEntity.ok(promoCodeService.create(request));
    }

    @PostMapping("/validate")
    public ResponseEntity<PromoCodeResponse> validate(@Valid @RequestBody PromoCodeValidateRequest request) {
        return ResponseEntity.ok(promoCodeService.validate(request));
    }

    @GetMapping
    public ResponseEntity<PromoCodeResponse> list() {
        return ResponseEntity.ok(promoCodeService.listAll());
    }

    @PatchMapping("/{code}/deactivate")
    public ResponseEntity<PromoCodeResponse> deactivate(@PathVariable String code) {
        return ResponseEntity.ok(promoCodeService.deactivate(code));
    }
}

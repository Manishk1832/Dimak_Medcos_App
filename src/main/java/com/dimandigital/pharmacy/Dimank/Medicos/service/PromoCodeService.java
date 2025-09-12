package com.dimandigital.pharmacy.Dimank.Medicos.service;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.PromoCodeCreateRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.PromoCodeValidateRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.PromoCodeResponse;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.PromoCode;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.DiscountType;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.PromoCodeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class PromoCodeService {

    private final PromoCodeRepository promoCodeRepository;

    @Transactional
    public PromoCodeResponse create(PromoCodeCreateRequest request) {
        if (promoCodeRepository.existsByCodeIgnoreCase(request.getCode())) {
            return new PromoCodeResponse("Promo code already exists", 400, null);
        }
        if (request.getValidTo().isBefore(request.getValidFrom())) {
            return new PromoCodeResponse("validTo must be after validFrom", 400, null);
        }
        PromoCode entity = PromoCode.builder()
                .code(request.getCode().trim().toUpperCase())
                .discountType(request.getDiscountType())
                .discountValue(request.getDiscountValue())
                .maxDiscountAmount(request.getMaxDiscountAmount())
                .validFrom(request.getValidFrom())
                .validTo(request.getValidTo())
                .maxRedemptions(request.getMaxRedemptions())
                .redemptionsUsed(0)
                .active(true)
                .build();
        promoCodeRepository.save(entity);
        return new PromoCodeResponse("Promo code created", 200, Collections.singletonList(entity));
    }

    public PromoCodeResponse listAll() {
        List<PromoCode> all = promoCodeRepository.findAll();
        return new PromoCodeResponse("OK", 200, all);
    }

    public PromoCodeResponse validate(PromoCodeValidateRequest request) {
        PromoCode promo = promoCodeRepository.findByCodeIgnoreCase(request.getCode())
                .orElse(null);
        if (promo == null || !promo.getActive()) {
            return new PromoCodeResponse("Invalid or inactive code", 400, null);
        }
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(promo.getValidFrom()) || now.isAfter(promo.getValidTo())) {
            return new PromoCodeResponse("Code not in valid period", 400, null);
        }
        if (promo.getRedemptionsUsed() >= promo.getMaxRedemptions()) {
            return new PromoCodeResponse("Redemption limit reached", 400, null);
        }

        // compute discounted amount (not persisted here)
        double discount;
        if (promo.getDiscountType() == DiscountType.PERCENTAGE) {
            discount = request.getCartTotal() * (promo.getDiscountValue() / 100.0);
        } else {
            discount = promo.getDiscountValue();
        }
        if (promo.getMaxDiscountAmount() != null) {
            discount = Math.min(discount, promo.getMaxDiscountAmount());
        }
        double payable = Math.max(0.0, request.getCartTotal() - discount);

        // Return promo with computed totals added as transient-style fields via message
        return new PromoCodeResponse(
                String.format("Valid. discount=%.2f, payable=%.2f", discount, payable),
                200,
                Collections.singletonList(promo)
        );
    }

    @Transactional
    public PromoCodeResponse deactivate(String code) {
        PromoCode promo = promoCodeRepository.findByCodeIgnoreCase(code)
                .orElse(null);
        if (promo == null) {
            return new PromoCodeResponse("Not found", 404, null);
        }
        promo.setActive(false);
        promoCodeRepository.save(promo);
        return new PromoCodeResponse("Deactivated", 200, Collections.singletonList(promo));
    }
}



package com.dimandigital.pharmacy.Dimank.Medicos.service;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.CreateOrderRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.OrderResponse;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.*;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.DiscountType;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.OrderStatus;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.CartRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.OrderRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.PromoCodeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.dimandigital.pharmacy.Dimank.Medicos.util.Messages;

import java.math.BigDecimal;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final PromoCodeRepository promoCodeRepository;

    @Transactional
    public OrderResponse createFromCart(CreateOrderRequest request) {
        Cart cart = cartRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new RuntimeException(Messages.ERR_CART_NOT_FOUND));
        if (cart.getItems().isEmpty()) {
            return new OrderResponse(Messages.CART_UPDATED, 400, null);
        }

        BigDecimal subTotal = cart.getItems().stream()
                .map(i -> BigDecimal.valueOf(i.getQuantity())
                        .multiply(BigDecimal.valueOf(i.getMedicine().getCurrentSellingPrice())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal discount = BigDecimal.ZERO;
        String applied = null;
        if (request.getPromoCode() != null && !request.getPromoCode().isBlank()) {
            PromoCode promo = promoCodeRepository.findByCodeIgnoreCase(request.getPromoCode()).orElse(null);
            if (promo != null) {
                if (promo.getDiscountType() == DiscountType.PERCENTAGE) {
                    discount = subTotal.multiply(BigDecimal.valueOf(promo.getDiscountValue() / 100.0));
                } else {
                    discount = BigDecimal.valueOf(promo.getDiscountValue());
                }
                if (promo.getMaxDiscountAmount() != null) {
                    discount = discount.min(BigDecimal.valueOf(promo.getMaxDiscountAmount()));
                }
                applied = promo.getCode();
            }
        }

        BigDecimal total = subTotal.subtract(discount);

        Order order = Order.builder()
                .userId(request.getUserId())
                .status(OrderStatus.CREATED)
                .subTotal(subTotal)
                .discount(discount)
                .total(total)
                .appliedPromoCode(applied)
                .build();

        order.setItems(cart.getItems().stream().map(ci -> OrderItem.builder()
                .order(order)
                .medicine(ci.getMedicine())
                .quantity(ci.getQuantity())
                .price(BigDecimal.valueOf(ci.getMedicine().getCurrentSellingPrice()))
                .build()).collect(Collectors.toList()));

        orderRepository.save(order);

        cart.getItems().clear();
        cartRepository.save(cart);

        return new OrderResponse(Messages.ORDER_CREATED, 200, order);
    }

    public OrderResponse getById(java.util.UUID orderId) {
        Order order = orderRepository.findById(orderId).orElse(null);
        return new OrderResponse(order != null ? Messages.OK : Messages.ORDER_NOT_FOUND, order != null ? 200 : 404,
                order);
    }

    public com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineResponseDto listByUser(java.util.UUID userId) {
        var list = orderRepository.findByUserId(userId);
        return new com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineResponseDto(Messages.OK, 200,
                (java.util.List) list);
    }

    public com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineResponseDto listAll() {
        var list = orderRepository.findAll();
        return new com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineResponseDto(Messages.OK, 200,
                (java.util.List) list);
    }

    @jakarta.transaction.Transactional
    public OrderResponse updateStatus(java.util.UUID orderId,
            com.dimandigital.pharmacy.Dimank.Medicos.entity.type.OrderStatus status) {
        var order = orderRepository.findById(orderId).orElse(null);
        if (order == null)
            return new OrderResponse(Messages.ORDER_NOT_FOUND, 404, null);
        order.setStatus(status);
        orderRepository.save(order);
        return new OrderResponse(Messages.UPDATED, 200, order);
    }
}

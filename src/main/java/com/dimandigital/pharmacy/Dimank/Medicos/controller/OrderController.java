package com.dimandigital.pharmacy.Dimank.Medicos.controller;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.CreateOrderRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.OrderResponse;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.MedicineResponseDto;
import com.dimandigital.pharmacy.Dimank.Medicos.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody CreateOrderRequest request) {
        return ResponseEntity.ok(orderService.createFromCart(request));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getById(@PathVariable java.util.UUID orderId) {
        return ResponseEntity.ok(orderService.getById(orderId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<MedicineResponseDto> listByUser(@PathVariable java.util.UUID userId) {
        return ResponseEntity.ok(orderService.listByUser(userId));
    }

    @GetMapping
    public ResponseEntity<MedicineResponseDto> listAll() {
        return ResponseEntity.ok(orderService.listAll());
    }

    @PatchMapping("/{orderId}/status")
    public ResponseEntity<OrderResponse> updateStatus(@PathVariable java.util.UUID orderId,
            @RequestParam com.dimandigital.pharmacy.Dimank.Medicos.entity.type.OrderStatus status) {
        return ResponseEntity.ok(orderService.updateStatus(orderId, status));
    }
}

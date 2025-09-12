package com.dimandigital.pharmacy.Dimank.Medicos.controller;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.AddCartItemRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.UpdateCartItemRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.CartViewResponse;
import com.dimandigital.pharmacy.Dimank.Medicos.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/item")
    public ResponseEntity<CartViewResponse> addItem(@Valid @RequestBody AddCartItemRequest request) {
        return ResponseEntity.ok(cartService.addItem(request));
    }

    @PutMapping("/item")
    public ResponseEntity<CartViewResponse> updateItem(@Valid @RequestBody UpdateCartItemRequest request) {
        return ResponseEntity.ok(cartService.updateItem(request));
    }

    @DeleteMapping("/item/{userId}/{medicineId}")
    public ResponseEntity<CartViewResponse> removeItem(@PathVariable UUID userId, @PathVariable UUID medicineId) {
        return ResponseEntity.ok(cartService.removeItem(userId, medicineId));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CartViewResponse> viewCart(@PathVariable UUID userId) {
        return ResponseEntity.ok(cartService.viewCart(userId));
    }

    @PostMapping("/user/{userId}/item")
    public ResponseEntity<CartViewResponse> addItemForUser(@PathVariable UUID userId,
            @Valid @RequestBody com.dimandigital.pharmacy.Dimank.Medicos.dto.request.AddCartItemRequest request) {
        return ResponseEntity.ok(cartService.addItemForUser(userId, request));
    }

    @DeleteMapping("/{userId}/items")
    public ResponseEntity<CartViewResponse> clearCart(@PathVariable UUID userId) {
        return ResponseEntity.ok(cartService.clearCart(userId));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<CartViewResponse> deleteCart(@PathVariable UUID userId) {
        return ResponseEntity.ok(cartService.deleteCart(userId));
    }
}

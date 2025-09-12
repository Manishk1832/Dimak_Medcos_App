package com.dimandigital.pharmacy.Dimank.Medicos.service;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.AddCartItemRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.UpdateCartItemRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.CartViewResponse;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.*;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.CartRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.MedicineRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.UserRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.User;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.Role;
import com.dimandigital.pharmacy.Dimank.Medicos.util.Messages;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final MedicineRepository medicineRepository;
    private final UserRepository userRepository;

    @Transactional
    public CartViewResponse addItem(AddCartItemRequest request) {
        Cart cart = cartRepository.findByUserId(request.getUserId()).orElseGet(() -> {
            Cart c = new Cart();
            c.setUserId(request.getUserId());
            return cartRepository.save(c);
        });

        Medicine medicine = medicineRepository.findById(request.getMedicineId())
                .orElseThrow(() -> new RuntimeException(Messages.ERR_MEDICINE_NOT_FOUND));

        Optional<CartItem> existing = cart.getItems().stream()
                .filter(i -> i.getMedicine().getMedicineId().equals(medicine.getMedicineId()))
                .findFirst();
        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + request.getQuantity());
        } else {
            CartItem item = CartItem.builder().cart(cart).medicine(medicine).quantity(request.getQuantity()).build();
            cart.getItems().add(item);
        }
        cartRepository.save(cart);
        return new CartViewResponse(Messages.CART_ITEM_ADDED, 200, cart);
    }

    @Transactional
    public CartViewResponse updateItem(UpdateCartItemRequest request) {
        Cart cart = cartRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new RuntimeException(Messages.ERR_CART_NOT_FOUND));
        cart.getItems().removeIf(i -> i.getQuantity() <= 0);
        cart.getItems().forEach(i -> {
            if (i.getMedicine().getMedicineId().equals(request.getMedicineId())) {
                i.setQuantity(request.getQuantity());
            }
        });
        cart.getItems().removeIf(i -> i.getQuantity() <= 0);
        cartRepository.save(cart);
        return new CartViewResponse(Messages.CART_UPDATED, 200, cart);
    }

    public CartViewResponse viewCart(UUID userId) {
        Cart cart = cartRepository.findByUserId(userId).orElse(null);
        return new CartViewResponse(Messages.OK, 200, cart);
    }

    @Transactional
    public CartViewResponse removeItem(UUID userId, UUID medicineId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException(Messages.ERR_CART_NOT_FOUND));
        cart.getItems().removeIf(i -> i.getMedicine().getMedicineId().equals(medicineId));
        cartRepository.save(cart);
        return new CartViewResponse(Messages.CART_ITEM_REMOVED, 200, cart);
    }

    @Transactional
    public CartViewResponse addItemForUser(UUID targetUserId, AddCartItemRequest request) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User currentUser = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException(Messages.ERR_AUTH_USER_NOT_FOUND));
        if (!(currentUser.getRole() == Role.ADMIN || currentUser.getRole() == Role.PHARMACIST)) {
            throw new RuntimeException(Messages.ERR_INSUFFICIENT_PERMISSIONS);
        }

        AddCartItemRequest effective = new AddCartItemRequest(targetUserId, request.getMedicineId(),
                request.getQuantity());
        return addItem(effective);
    }

    @Transactional
    public CartViewResponse clearCart(UUID userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException(Messages.ERR_CART_NOT_FOUND));
        cart.getItems().clear();
        cartRepository.save(cart);
        return new CartViewResponse(Messages.CART_CLEARED, 200, cart);
    }

    @Transactional
    public CartViewResponse deleteCart(UUID userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException(Messages.ERR_CART_NOT_FOUND));
        cartRepository.delete(cart);
        return new CartViewResponse(Messages.CART_DELETED, 200, null);
    }
}

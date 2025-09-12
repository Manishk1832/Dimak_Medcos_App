package com.dimandigital.pharmacy.Dimank.Medicos.repository;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CartItemRepository extends JpaRepository<CartItem, UUID> {
}
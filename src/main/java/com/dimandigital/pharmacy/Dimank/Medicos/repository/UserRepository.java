package com.dimandigital.pharmacy.Dimank.Medicos.repository;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
   Optional<User> findByEmail(String email);
   Optional<User> findByUserId(UUID userId);
}

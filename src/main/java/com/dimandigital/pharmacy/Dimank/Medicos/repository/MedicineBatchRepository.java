package com.dimandigital.pharmacy.Dimank.Medicos.repository;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.MedicineBatch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MedicineBatchRepository extends JpaRepository<MedicineBatch, UUID> {
}
package com.dimandigital.pharmacy.Dimank.Medicos.repository;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.Distributor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DistributorRepository extends JpaRepository<Distributor, UUID> {
}
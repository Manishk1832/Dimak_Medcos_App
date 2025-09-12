package com.dimandigital.pharmacy.Dimank.Medicos.repository;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.Medicine;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MedicineRepository extends JpaRepository<Medicine, UUID> {

    Optional<Medicine> findByNameAndManufacturer(String name, String manufacturer);

    // Use default JpaRepository#findAll(Pageable) instead of native

    List<Medicine> findByNameContainingIgnoreCase(String name);

    List<Medicine> findByCategory(Category category);

    @Query("SELECT m FROM Medicine m WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(m.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Medicine> searchByNameOrCategory(@Param("keyword") String keyword);

    boolean existsByNameAndManufacturer(String name, String manufacturer);
}
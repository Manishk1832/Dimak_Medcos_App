package com.dimandigital.pharmacy.Dimank.Medicos.entity;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.Category;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Entity
@Table(name = "medicines")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Medicine {
    @Id
    @GeneratedValue
    private UUID medicineId;

    @Column(nullable = false, unique = true, updatable = false)
    private String medicineCode;

    @Column(nullable = false)
    private String name;

    @Column(nullable = true)
    private String medicineImageUrl;

    @Column(nullable = false)
    private String manufacturer;

    @Column(nullable = true, length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    private Category category;

    private String dosage;

    private String packSize;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT FALSE")
    private boolean isRxRequired = false;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "medicine", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonManagedReference
    @Builder.Default
    private List<MedicineBatch> batches = new ArrayList<>();

    @Transient
    public Double getCurrentSellingPrice() {
        return getAvailableBatch().stream()
                .min(Comparator.comparing(MedicineBatch::getExpiryDate))
                .map(MedicineBatch::getSellingPrice)
                .orElse(0.0);
    }

    @Transient
    public Double getCurrentMrp() {
        return getAvailableBatch()
                .stream().min(Comparator.comparing(MedicineBatch::getExpiryDate))
                .map(MedicineBatch::getMrpPrice)
                .orElse(0.0);
    }

    @Transient
    public Integer getAvailableStock() {
        return getAvailableBatch().stream()
                .mapToInt(MedicineBatch::getQuantity)
                .sum();

    }

    @Transient
    private List<MedicineBatch> getAvailableBatch() {
        List<MedicineBatch> safeBatches = (batches == null) ? new ArrayList<>() : batches;
        return safeBatches.stream().filter(batch -> batch.getExpiryDate().isAfter(LocalDateTime.now()))
                .filter(batch -> batch.getQuantity() > 0)
                .collect(Collectors.toList());
    }

    @PrePersist
    public void generateMedicineCode() {
        if (this.medicineCode == null) {
            this.medicineCode = name.substring(0, Math.min(name.length(), 3)).toUpperCase()
                    + "-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }

    }

}

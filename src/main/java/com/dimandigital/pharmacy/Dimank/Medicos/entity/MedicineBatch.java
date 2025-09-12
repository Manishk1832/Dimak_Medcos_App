package com.dimandigital.pharmacy.Dimank.Medicos.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.fasterxml.jackson.annotation.JsonBackReference;
import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "medicine_batches")
@Builder
@Entity
public class MedicineBatch {

    @Id
    @GeneratedValue
    @Column(name = "batch_id", updatable = false, nullable = false)
    private UUID batchId;

    @Column(nullable = false, unique = true)
    private String batchNumber;

    @Column(nullable = false)
    private Double mrpPrice;

    @Column(nullable = false)
    private Double sellingPrice;

    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private LocalDateTime expiryDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medicine_id", nullable = false)
    @JsonBackReference
    private Medicine medicine;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}

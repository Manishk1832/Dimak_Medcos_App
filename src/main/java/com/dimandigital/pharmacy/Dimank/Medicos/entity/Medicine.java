package com.dimandigital.pharmacy.Dimank.Medicos.entity;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.Category;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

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

    @Column(nullable = false,unique = true,updatable = false)
    private String medicineCode;

    @Column(nullable = false)
    private String name;

    @Column(nullable = true)
    private String medicineImageUrl;

    @Column(nullable = false)
    private String manufacturer;

    @Column(nullable = true,length = 1000)
    private String description;

    @Column(nullable = false)
    private Integer stock;

    @Enumerated(EnumType.STRING)
    private Category category;

    private String dosage;

    private String packSize;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "medicine",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<MedicineBatch> batches = new ArrayList<>();


    @PrePersist
    public void generateMedicineCode(){
        if(this.medicineCode == null){
            this.medicineCode = name + UUID.randomUUID().toString().substring(0,5).toUpperCase();
        }

    }



}

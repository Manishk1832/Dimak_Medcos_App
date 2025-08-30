package com.dimandigital.pharmacy.Dimank.Medicos.entity;

import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.PaymentMethod;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue
    private UUID paymentId;

    @ManyToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    private double amount;

    private PaymentMethod paymentMethod;

    private PaymentStatus status;

    private LocalDateTime paymentDate = LocalDateTime.now();



}

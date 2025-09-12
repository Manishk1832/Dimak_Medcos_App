package com.dimandigital.pharmacy.Dimank.Medicos.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private String provider;

    @Column(nullable = false)
    private String status; // SUCCESS, FAILED

    private String transactionId;

    @CreationTimestamp
    private LocalDateTime createdAt;
}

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

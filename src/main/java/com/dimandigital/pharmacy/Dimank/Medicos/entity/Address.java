package com.dimandigital.pharmacy.Dimank.Medicos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "addresses")
public class Address {
    @Id
    @GeneratedValue
    private UUID addressId;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @Column(nullable = false,length = 100)
    private String street;

    @Column(nullable = false,length = 50)
    private String city;

    @Column(nullable = false,length = 50)
    private String district;

    @Column(nullable = false,length = 50)
    private String state;

    @Column(nullable = false,length = 6)
    private String pinCode;

    @Column(length = 100)
    private String landmark;

    private Double latitude;

    private Double longitude;


}

package com.dimandigital.pharmacy.Dimank.Medicos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Distributor {

    @Id
    @GeneratedValue
    private UUID distributorId;

    private String name;

    @Column(unique = true)
    private String email;

    @Column(length = 15)
    private String phone;

    @Column(length = 255,nullable = true)
    private String address;

    @Column(unique = true,length = 20,nullable = true)
    private String gstNumber;

    @Column(name = "status",nullable = false)
    private Boolean active = true;


}

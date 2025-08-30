package com.dimandigital.pharmacy.Dimank.Medicos.entity.type;

public enum Status {
    PENDING,        // waiting for pharmacist approval
    APPROVED,       // approved by pharmacist
    PACKED,         // medicine packed and ready
    SHIPPED,        // handed over to delivery
    DELIVERED,      // delivered to customer
    CANCELLED,      // cancelled by user/pharmacist
    RETURNED,       // returned by customer
    FAILED
}

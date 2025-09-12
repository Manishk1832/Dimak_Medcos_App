package com.dimandigital.pharmacy.Dimank.Medicos.service;

import com.dimandigital.pharmacy.Dimank.Medicos.dto.request.RecordPaymentRequest;
import com.dimandigital.pharmacy.Dimank.Medicos.dto.response.PaymentResponse;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.Order;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.Payment;
import com.dimandigital.pharmacy.Dimank.Medicos.entity.type.OrderStatus;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.OrderRepository;
import com.dimandigital.pharmacy.Dimank.Medicos.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import com.dimandigital.pharmacy.Dimank.Medicos.util.Messages;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    @Transactional
    public PaymentResponse record(RecordPaymentRequest request) {
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException(Messages.ORDER_NOT_FOUND));

        Payment payment = Payment.builder()
                .order(order)
                .amount(request.getAmount())
                .provider(request.getProvider())
                .status(request.getStatus())
                .transactionId(request.getTransactionId())
                .build();
        paymentRepository.save(payment);

        if ("SUCCESS".equalsIgnoreCase(request.getStatus())) {
            order.setStatus(OrderStatus.PAID);
        } else if ("FAILED".equalsIgnoreCase(request.getStatus())) {
            order.setStatus(OrderStatus.FAILED);
        }
        orderRepository.save(order);

        return new PaymentResponse(Messages.CREATED, 200, payment);
    }
}

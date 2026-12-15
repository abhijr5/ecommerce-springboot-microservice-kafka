package com.javahub.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.javahub.dto.PaymentRequest;
import com.javahub.entity.Payment;
import com.javahub.entity.PaymentMethod;
import com.javahub.entity.PaymentStatus;
import com.javahub.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public Payment createPayment(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setTransactionId("TXN-" + UUID.randomUUID());
        payment.setOrderId(request.getOrderId());
        payment.setUserId(request.getUserId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(parseMethod(request.getPaymentMethod()));
        payment.setPaymentStatus(parseStatus(request.getPaymentStatus(), PaymentStatus.PENDING));
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found: " + id));
    }

    public Payment updatePaymentStatus(Long id, PaymentStatus status) {
        Payment payment = getPaymentById(id);
        payment.setPaymentStatus(status);
        return paymentRepository.save(payment);
    }

    public List<Payment> getPaymentByOrderId(Long orderId) {
        return paymentRepository.findAll()
                .stream()
                .filter(payment -> payment.getOrderId() != null && payment.getOrderId().equals(orderId))
                .toList();
    }

    public void deletePayment(Long id) {
        Payment payment = getPaymentById(id);
        paymentRepository.delete(payment);
    }

    private PaymentMethod parseMethod(String value) {
        if (value == null || value.isBlank()) {
            throw new RuntimeException("Payment method is required");
        }
        String normalized = value.trim().toUpperCase();
        return switch (normalized) {
            case "CARD", "CREDIT_CARD" -> PaymentMethod.CREDIT_CARD;
            case "DEBIT_CARD" -> PaymentMethod.DEBIT_CARD;
            case "UPI" -> PaymentMethod.UPI;
            case "NET_BANKING", "BANK_TRANSFER" -> PaymentMethod.NET_BANKING;
            case "CASH", "CASH_ON_DELIVERY", "COD" -> PaymentMethod.CASH_ON_DELIVERY;
            default -> throw new RuntimeException("Invalid payment method: " + value);
        };
    }

    private PaymentStatus parseStatus(String value, PaymentStatus fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        String normalized = value.trim().toUpperCase();
        return switch (normalized) {
            case "PENDING" -> PaymentStatus.PENDING;
            case "SUCCESS", "COMPLETED" -> PaymentStatus.SUCCESS;
            case "FAILED" -> PaymentStatus.FAILED;
            case "REFUNDED" -> PaymentStatus.REFUNDED;
            default -> throw new RuntimeException("Invalid payment status: " + value);
        };
    }
}

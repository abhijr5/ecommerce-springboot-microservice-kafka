package com.javahub.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.javahub.entity.PaymentMethod;
import com.javahub.entity.PaymentStatus;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PaymentResponse {
	private Long id;

    private String transactionId;

    private Long orderId;

    private Long userId;

    private BigDecimal amount;

    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}

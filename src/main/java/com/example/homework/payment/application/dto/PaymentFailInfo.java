package com.example.homework.payment.application.dto;

import com.example.homework.payment.domain.PaymentFailure;

import java.time.LocalDateTime;
import java.util.UUID;

public record PaymentFailInfo(
        UUID id,
        String orderId,
        String paymentKey,
        String errorCode,
        String errorMessage,
        Long amount,
        LocalDateTime createdAt
) {

    public static PaymentFailInfo from(PaymentFailure failure) {
        return new PaymentFailInfo(
                failure.getId(),
                failure.getOrderId(),
                failure.getPaymentKey(),
                failure.getErrorCode(),
                failure.getErrorMessage(),
                failure.getAmount(),
                failure.getCreatedAt()
        );
    }
}
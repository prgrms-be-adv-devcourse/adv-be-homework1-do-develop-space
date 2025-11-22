package com.example.homework.payment.domain;

import com.example.homework.common.exception.ResourceNotFoundException;

import java.util.UUID;

public class PaymentNotFoundException extends ResourceNotFoundException {

    public PaymentNotFoundException(UUID paymentId) {
        super("Payment", paymentId);
    }
}


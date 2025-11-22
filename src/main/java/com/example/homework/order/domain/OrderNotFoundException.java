package com.example.homework.order.domain;

import com.example.homework.common.exception.ResourceNotFoundException;

import java.util.UUID;

public class OrderNotFoundException extends ResourceNotFoundException {

    public OrderNotFoundException(UUID orderId) {
        super("Order", orderId);
    }
}


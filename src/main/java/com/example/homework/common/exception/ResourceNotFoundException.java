package com.example.homework.common.exception;

import java.util.UUID;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resourceType, UUID resourceId) {
        super(String.format("%s not found with id: %s", resourceType, resourceId));
    }
}


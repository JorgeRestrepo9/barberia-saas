package com.barberia.dto;

import java.time.Instant;
import java.util.List;

public record ApiErrorResponse(
        Instant timestamp,
        int status,
        String code,
        String message,
        String path,
        List<FieldValidationError> fieldErrors
) {

    public record FieldValidationError(String field, String message) {
    }
}

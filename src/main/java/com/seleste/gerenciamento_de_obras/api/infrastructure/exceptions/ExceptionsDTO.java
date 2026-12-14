package com.seleste.gerenciamento_de_obras.api.infrastructure.exceptions;

import java.time.LocalDateTime;

public record ExceptionsDTO(
        LocalDateTime timestamp,
        int statusCode,
        String error,
        String message,
        String path
) {
}

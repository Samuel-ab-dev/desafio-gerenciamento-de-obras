package com.seleste.gerenciamento_de_obras.api.DTO.Request;

import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record BookUpdateDTO(
        String title,
        @Size(max = 240) String description,
        LocalDate publicationDate,
        LocalDate expositionDate,
        List<Long> authorsAdd,
        List<Long> authorsRemove) {
}

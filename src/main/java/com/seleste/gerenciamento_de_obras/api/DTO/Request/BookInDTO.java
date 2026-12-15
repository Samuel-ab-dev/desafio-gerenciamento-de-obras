package com.seleste.gerenciamento_de_obras.api.DTO.Request;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.BookBeanValidation;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

@BookBeanValidation
public record BookInDTO(
        String title,
        @Size(max = 240) String description,
        LocalDate publicationDate,
        LocalDate expositionDate,
        List<Long> authorsIDs
) {
}

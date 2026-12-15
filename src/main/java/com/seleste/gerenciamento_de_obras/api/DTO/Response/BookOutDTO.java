package com.seleste.gerenciamento_de_obras.api.DTO.Response;

import java.time.LocalDate;
import java.util.List;

public record BookOutDTO(
        Long id,
        String title,
        String description,
        LocalDate publicationDate,
        LocalDate expositionDate,
        List<AuthorSummaryDTO> author
) {
}

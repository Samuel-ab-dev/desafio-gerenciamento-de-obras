package com.seleste.gerenciamento_de_obras.api.DTO.Response;

import com.seleste.gerenciamento_de_obras.api.infrastructure.enums.BiologicalSexEnum;

import java.time.LocalDate;
import java.util.List;

public record AuthorOutDTO(
        Long id,
        String name,
        BiologicalSexEnum biologicalSex,
        String email,
        LocalDate birthday,
        String country,
        String cpf,
        List<BookSummaryDTO> books
) {
}

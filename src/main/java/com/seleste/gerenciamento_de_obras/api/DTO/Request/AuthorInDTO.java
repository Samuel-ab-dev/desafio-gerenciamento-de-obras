package com.seleste.gerenciamento_de_obras.api.DTO.Request;

import com.seleste.gerenciamento_de_obras.api.DTO.Response.AuthorOutDTO;
import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.CpfAnnotation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import com.seleste.gerenciamento_de_obras.api.infrastructure.enums.BiologicalSexEnum;

import java.time.LocalDate;
import java.util.List;

public record AuthorInDTO(
        String name,
        BiologicalSexEnum biologicalSex,
        String email,
        LocalDate birthday,
        String country,
        @CpfAnnotation
        String cpf,
        List<Long> booksIDs
        ) {
}

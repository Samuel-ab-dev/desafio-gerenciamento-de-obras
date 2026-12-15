package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint;

import com.seleste.gerenciamento_de_obras.api.DTO.Request.AuthorInDTO;
import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.AuthorCountryValidation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AuthorInDTOCountryValidator implements ConstraintValidator<AuthorCountryValidation, AuthorInDTO> {
    @Override
    public boolean isValid(AuthorInDTO author, ConstraintValidatorContext context) {
        if (author == null) {
            return true;
        }

        boolean isBrazilian = "BR".equalsIgnoreCase(author.country());

        boolean hasCpf = author.cpf() != null
                && !author.cpf().isBlank();

        if ("BR".equalsIgnoreCase(author.country())) {
            if (isBrazilian && !hasCpf) {
                context.disableDefaultConstraintViolation();

                context.buildConstraintViolationWithTemplate(
                                "CPF é obrigatório para autores brasileiros"
                        )
                        .addPropertyNode("cpf")
                        .addConstraintViolation();

                return false;
            }

        }
        return true;
    }
}

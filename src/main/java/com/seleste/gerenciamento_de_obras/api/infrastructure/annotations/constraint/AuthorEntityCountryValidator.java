package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.AuthorCountryValidation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AuthorEntityCountryValidator
        implements ConstraintValidator<AuthorCountryValidation, AuthorEntity> {
    @Override
    public boolean isValid(AuthorEntity author, ConstraintValidatorContext context) {
        if (author == null) {
            return true;
        }

        boolean isBrazilian = "BR".equalsIgnoreCase(author.getCountry());

        boolean hasCpf = author.getCpf() != null
                && !author.getCpf().isBlank();

        if ("BR".equalsIgnoreCase(author.getCountry())) {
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

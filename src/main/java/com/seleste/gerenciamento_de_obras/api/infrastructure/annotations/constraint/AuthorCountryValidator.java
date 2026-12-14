package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.AuthorCountryValidation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class AuthorCountryValidator
        implements ConstraintValidator<AuthorCountryValidation, AuthorEntity> {
    @Override
    public boolean isValid(AuthorEntity author, ConstraintValidatorContext context) {
        if (author == null) {
            return true;
        }

        if ("BR".equalsIgnoreCase(author.getCountry())) {
            if (author.getCpf() != null ||
                    !author.getCpf().isBlank()) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                                context.getDefaultConstraintMessageTemplate())
                        .addPropertyNode("cpf")
                        .addConstraintViolation();

                return false;
            }

        }
        return true;
    }
}

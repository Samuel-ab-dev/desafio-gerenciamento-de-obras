package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint.AuthorEntityCountryValidator;
import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint.AuthorInDTOCountryValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {
        AuthorEntityCountryValidator.class,
        AuthorInDTOCountryValidator.class})
public @interface AuthorCountryValidation {
    String message() default "CPF é obrigatório para autores brasileiros";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

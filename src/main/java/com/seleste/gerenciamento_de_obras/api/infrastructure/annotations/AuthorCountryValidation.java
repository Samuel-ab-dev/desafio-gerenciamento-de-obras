package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint.AuthorCountryValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AuthorCountryValidator.class)
public @interface AuthorCountryValidation {
    String message() default "Autor obrigatório";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint.BookEntityDateValidator;
import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint.BookInDTODateValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {
        BookEntityDateValidator.class,
        BookInDTODateValidator.class})

public @interface BookBeanValidation {
    String message() default "Data de publicação ou de exposição é obrigatória";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

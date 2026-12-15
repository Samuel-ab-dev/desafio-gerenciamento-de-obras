package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint.CPFConstraintValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD, ElementType.PARAMETER, ElementType.ANNOTATION_TYPE
})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CPFConstraintValidator.class)
public @interface CpfAnnotation {
    String message() default "CPF inválido";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

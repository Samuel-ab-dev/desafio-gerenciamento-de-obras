package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.BookBeanValidation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.BookEntity;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class BookEntityDateValidator implements
        ConstraintValidator<BookBeanValidation, BookEntity> {
    @Override
    public boolean isValid(BookEntity book, ConstraintValidatorContext context) {
        if (book == null) {
            return true;
        }

        return book.getPublicationDate() != null
                || book.getExpositionDate() != null;
    }
}

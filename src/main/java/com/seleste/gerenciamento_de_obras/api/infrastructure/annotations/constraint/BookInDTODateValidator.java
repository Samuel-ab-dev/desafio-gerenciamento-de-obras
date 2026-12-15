package com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.constraint;

import com.seleste.gerenciamento_de_obras.api.DTO.Request.BookInDTO;
import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.BookBeanValidation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.BookEntity;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class BookInDTODateValidator implements
        ConstraintValidator<BookBeanValidation, BookInDTO> {
    @Override
    public boolean isValid(BookInDTO book, ConstraintValidatorContext context) {
        if (book == null) {
            return true;
        }

        return book.publicationDate() != null
                || book.expositionDate() != null;
    }
}

package com.seleste.gerenciamento_de_obras.api.infrastructure.repositories;

import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookRepository extends JpaRepository<BookEntity, Long> {
    Optional<BookEntity> findByTitle(String title);
}

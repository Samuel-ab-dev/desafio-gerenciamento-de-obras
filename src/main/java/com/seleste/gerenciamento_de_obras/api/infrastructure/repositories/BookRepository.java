package com.seleste.gerenciamento_de_obras.api.infrastructure.repositories;

import com.seleste.gerenciamento_de_obras.api.DTO.Response.BookOutDTO;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface BookRepository extends JpaRepository<BookEntity, Long> {
    Optional<BookEntity> findByTitleIgnoreCase(String title);

    @Transactional
    void deleteByTitle(String title);

}

package com.seleste.gerenciamento_de_obras.api.infrastructure.repositories;

import com.seleste.gerenciamento_de_obras.api.DTO.Request.AuthorInDTO;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<AuthorEntity, Long> {
    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);

    Optional<AuthorEntity> findByEmail(String email);

    Optional<AuthorEntity> findByCpf(String cpf);

    List<AuthorEntity> findDistinctByBooks_TitleContainingIgnoreCase(String title);

    @Transactional
    void deleteByName(String name);

    List<AuthorEntity> findAllById(List<AuthorInDTO> authorInDTOS);
}

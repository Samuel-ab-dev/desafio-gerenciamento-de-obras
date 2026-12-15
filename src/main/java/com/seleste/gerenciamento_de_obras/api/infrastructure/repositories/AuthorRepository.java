package com.seleste.gerenciamento_de_obras.api.infrastructure.repositories;

import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthorRepository extends JpaRepository<AuthorEntity, Long> {
    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);

    Optional<AuthorEntity> findByEmail(String email);

    Optional<AuthorEntity> findByCpf(String cpf);
}

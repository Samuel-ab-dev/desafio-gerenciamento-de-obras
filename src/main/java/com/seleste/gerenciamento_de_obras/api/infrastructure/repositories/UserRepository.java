package com.seleste.gerenciamento_de_obras.api.infrastructure.repositories;

import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByUsername(String username);

    Optional<UserEntity> findByUsername(String username);
}

package com.seleste.gerenciamento_de_obras.api.business.service;

import com.seleste.gerenciamento_de_obras.api.DTO.Request.UserInDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Response.UserOutDTO;
import com.seleste.gerenciamento_de_obras.api.business.converter.UserConverter;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.UserEntity;
import com.seleste.gerenciamento_de_obras.api.infrastructure.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository repository;
    private final UserConverter converter;

    public UserService(UserRepository repository, UserConverter converter) {
        this.repository = repository;
        this.converter = converter;
    }

    public UserEntity getUserEntityByUsername(String username) {
        return repository.findByUsername(username).orElseThrow(() ->
                new RuntimeException("Usuário não encontrado"));
    }

    public UserOutDTO findUserByUsername(String username) {
        return converter.toUserOutDTO(getUserEntityByUsername(username));
    }

    public UserOutDTO saveUser(UserInDTO inDTO) {
        UserEntity user = converter.toUserEntity(inDTO);
        usernameVerification(inDTO.username());
        var savedUser = repository.save(user);
        return converter.toUserOutDTO(savedUser);
    }

    public void usernameVerification(String username) {
        if (repository.existsByUsername(username)) {
            throw new IllegalArgumentException("Usuário já cadastrado");
        }
    }

    public List<UserOutDTO> getAllUsers() {
        List<UserEntity> users = repository.findAll();
        return converter.toUserOutDTOList(users);
    }
}

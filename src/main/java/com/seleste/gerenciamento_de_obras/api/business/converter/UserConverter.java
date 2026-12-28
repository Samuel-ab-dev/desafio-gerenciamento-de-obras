package com.seleste.gerenciamento_de_obras.api.business.converter;

import com.seleste.gerenciamento_de_obras.api.DTO.Request.AuthorInDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Request.UserInDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Response.UserOutDTO;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserConverter {
    //Request User
    UserEntity toUserEntity(UserInDTO inDto);

    UserInDTO toUserInDto(UserEntity entity);

    List<UserEntity> toUserInDTOList(List<UserInDTO> inDTO);

    //Response User
    UserEntity toUserEntity(UserOutDTO outDTO);

    UserOutDTO toUserOutDTO(UserInDTO inDTO);

    UserOutDTO toUserOutDTO(UserEntity entity);

    List<UserOutDTO> toUserOutDTOList(List<UserEntity> entity);


}

package com.seleste.gerenciamento_de_obras.api.business.converter;

import com.seleste.gerenciamento_de_obras.api.DTO.Request.AuthorInDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Request.AuthorUpdateDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Response.AuthorOutDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Response.BookSummaryDTO;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.BookEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AuthorConverter {
    //Request Author
    AuthorEntity toAuthorEntity(AuthorInDTO inDTO);

    AuthorInDTO toAuthorInDTO(AuthorEntity entity);

    List<AuthorEntity> toAuthorEntitiesInDTO(List<AuthorInDTO> inDTO);

    List<AuthorInDTO> toAuthorInDTOList(List<AuthorEntity> entities);

    //Response Author

    AuthorEntity toAuthorEntity(AuthorOutDTO outDTO);

    @Mapping(target = "books", source = "books")
    AuthorOutDTO toAuthorOutDTO(AuthorEntity entity);

    BookSummaryDTO toBookSummaryDTO(BookEntity entity);

    List<BookSummaryDTO> toBookSummaryDTOs(List<BookEntity> books);

    List<AuthorEntity> toAuthorEntitiesOutDTO(List<AuthorOutDTO> outDTO);

    List<AuthorOutDTO> toAuthorOutDTOList(List<AuthorEntity> entities);

    @Mapping(target = "books", ignore = true)
    @Mapping(target = "id", ignore = true)
    void updateAuthorEntity(AuthorUpdateDTO inDTO,
                            @MappingTarget AuthorEntity entity);
}

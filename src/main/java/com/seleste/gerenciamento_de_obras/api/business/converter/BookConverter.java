package com.seleste.gerenciamento_de_obras.api.business.converter;

import com.seleste.gerenciamento_de_obras.api.DTO.Request.BookUpdateDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Response.AuthorSummaryDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Request.BookInDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Response.BookOutDTO;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.BookEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface BookConverter {
    //Request Book
    BookEntity toBookEntity(BookInDTO inDTO);

    List<BookEntity> toBookEntities(List<BookInDTO> inDTO);

    //Response Author

    BookEntity toBookEntity(BookOutDTO outDTO);

    BookOutDTO toBookOutDTO(BookInDTO inDTO);

    BookOutDTO toBookOutDTO(BookEntity entity);


    AuthorSummaryDTO toAuthorSummaryDTO(AuthorEntity entity);

    List<AuthorSummaryDTO> toAuthorSummaryDTO(List<AuthorEntity> authors);

    List<BookOutDTO> toBookOutDTOList(List<BookEntity> entities);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "authors", ignore = true)
    void updateBookEntity(
            BookUpdateDTO updateDTO,
            @MappingTarget BookEntity entity
    );

}

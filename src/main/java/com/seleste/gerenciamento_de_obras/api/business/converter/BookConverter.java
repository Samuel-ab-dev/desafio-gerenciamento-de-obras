package com.seleste.gerenciamento_de_obras.api.business.converter;

import com.seleste.gerenciamento_de_obras.api.DTO.Response.AuthorSummaryDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Request.BookInDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Response.BookOutDTO;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.BookEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookConverter {
    //Request Book
    BookEntity toBookEntity(BookInDTO inDTO);

    List<BookEntity> toBookEntities(List<BookInDTO> inDTO);

    //Response Author

    BookEntity toBookEntity(BookOutDTO outDTO);

    BookOutDTO toBookOutDTO(BookEntity entity);

    AuthorSummaryDTO toAuthorSummaryDTO(AuthorEntity entity);

    List<AuthorSummaryDTO> toAuthorSummaryDTO(List<AuthorEntity> authors);

    List<BookOutDTO> toBookOutDTOList(List<BookEntity> entities);
}

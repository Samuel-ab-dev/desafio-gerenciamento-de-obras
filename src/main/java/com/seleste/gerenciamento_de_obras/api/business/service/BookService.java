package com.seleste.gerenciamento_de_obras.api.business.service;

import com.seleste.gerenciamento_de_obras.api.DTO.Request.BookInDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Request.BookUpdateDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Response.BookOutDTO;
import com.seleste.gerenciamento_de_obras.api.business.converter.BookConverter;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.BookEntity;
import com.seleste.gerenciamento_de_obras.api.infrastructure.repositories.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class BookService {

    private final AuthorService authorService;
    private final BookConverter converter;
    private final BookRepository repository;

    public BookService(BookConverter converter,
                       AuthorService authorService,
                       BookRepository repository) {
        this.authorService = authorService;
        this.converter = converter;
        this.repository = repository;
    }

    public BookOutDTO createNewBook(BookInDTO inDTO) {
        if (Objects.isNull(inDTO)) {
            throw new RuntimeException("Dados do livro não encontrados");
        }

        BookEntity entity = converter.toBookEntity(inDTO);
        var savedBook = repository.save(entity);
        return converter.toBookOutDTO(savedBook);
    }

    public BookOutDTO findBookByTitle(String title) {
        var book = repository.findByTitleIgnoreCase(title).orElseThrow(() ->
                new RuntimeException("Livro não encontrado"));

        return converter.toBookOutDTO(book);
    }

    public BookOutDTO updateBookInfo(Long id, BookUpdateDTO updateDTO) {
        if (Objects.isNull(updateDTO)) {
            throw new RuntimeException("Dados do livro não encontrados");
        }
        BookEntity entity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Livro não encontrado"));

        converter.updateBookEntity(updateDTO, entity);
        addAuthors(entity, updateDTO.authorsAdd());
        removeAuthors(entity, updateDTO.authorsRemove());
        return converter.toBookOutDTO(entity);
    }

    private void addAuthors(BookEntity book, List<Long> authorsIDs) {
        if (Objects.isNull(authorsIDs) || authorsIDs.isEmpty()) {
            return;
        }

        var authors = authorService.findAuthorsByIDs(authorsIDs);

        authors.forEach(author -> {
            book.getAuthors().add(author);
            author.getBooks().add(book);
        });
    }

    private void removeAuthors(BookEntity book, List<Long> authorsIDs) {
        if (Objects.isNull(authorsIDs) || authorsIDs.isEmpty()) {
            return;
        }

        var authors = authorService.findAuthorsByIDs(authorsIDs);

        authors.forEach(author -> {
            book.getAuthors().remove(author);
            author.getBooks().remove(book);
        });
    }

    public void deleteBookByTitle(String title) {
        repository.deleteByTitle(title);
    }
}

package com.seleste.gerenciamento_de_obras.api.business.service;

import com.seleste.gerenciamento_de_obras.api.DTO.Request.AuthorInDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Request.AuthorUpdateDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Request.BookInDTO;
import com.seleste.gerenciamento_de_obras.api.DTO.Response.AuthorOutDTO;
import com.seleste.gerenciamento_de_obras.api.business.converter.AuthorConverter;
import com.seleste.gerenciamento_de_obras.api.business.converter.BookConverter;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.AuthorEntity;
import com.seleste.gerenciamento_de_obras.api.infrastructure.entity.BookEntity;
import com.seleste.gerenciamento_de_obras.api.infrastructure.repositories.AuthorRepository;
import com.seleste.gerenciamento_de_obras.api.infrastructure.repositories.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class AuthorService {
    private final AuthorConverter converter;
    private final AuthorRepository repository;
    private final BookConverter bookConverter;
    private final BookRepository bookRepository;

    public AuthorService(AuthorConverter converter, AuthorRepository repository,
                         BookConverter bookConverter, BookRepository bookRepository) {
        this.converter = converter;
        this.repository = repository;
        this.bookRepository = bookRepository;
        this.bookConverter = bookConverter;
    }

    @Transactional
    public AuthorOutDTO createNewAuthor(AuthorInDTO inDTO) {
        if (Objects.isNull(inDTO)) {
            throw new RuntimeException("Dados do autor não encontrados");
        }

        AuthorEntity entity = converter.toAuthorEntity(inDTO);

        if (Objects.nonNull(inDTO.booksIDs())) {
            List<BookEntity> books = findBooksById(inDTO.booksIDs());

            entity.getBooks().addAll(books);

            books.forEach(book -> book.getAuthors().add(entity));
        }

        var savedAuthor = repository.save(entity);
        return converter.toAuthorOutDTO(savedAuthor);
    }

    public AuthorOutDTO findAuthorByID(Long id) {
        AuthorEntity entity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Autor não encontrado"));

        return converter.toAuthorOutDTO(entity);
    }

    public List<AuthorEntity> findAuthorsByIDs(List<Long> ids) {
        var entity = repository.findAllById(ids);
        long distinctIDs = ids.stream()
                .distinct()
                .count();

        if (entity.size() != distinctIDs) {
            throw new RuntimeException(
                    "Um ou mais autores não foram encontrados"
            );
        }

      return  entity;
    }

    public AuthorOutDTO findAuthorByEmail(String email) {
        AuthorEntity entity = repository.findByEmail(email).orElseThrow(() ->
                new RuntimeException("Autor não encontrado"));

        return converter.toAuthorOutDTO(entity);
    }

    public List<AuthorOutDTO> searchAuthorsList() {
        return repository.findAll()
                .stream()
                .map(converter::toAuthorOutDTO)
                .toList();
    }

    public List<AuthorOutDTO> searchAuthorsByBooksTitle(String title) {
        return repository.findDistinctByBooks_TitleContainingIgnoreCase(title)
                .stream()
                .map(converter::toAuthorOutDTO)
                .toList();
    }

    @Transactional
    public AuthorOutDTO updateAuthorInfo(Long id, AuthorUpdateDTO inDTO) {
        AuthorEntity entity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Autor não encontrado"));

        converter.updateAuthorEntity(inDTO, entity);

        addBooks(entity, inDTO.booksAdd());
        removeBooks(entity, inDTO.booksRemove());

        return converter.toAuthorOutDTO(entity);
    }

    private void addBooks(AuthorEntity entity, List<BookInDTO> booksDTO) {
        if (Objects.isNull(booksDTO) || booksDTO.isEmpty()) {
            return;
        }

        booksDTO.forEach(bookDTO -> {

            BookEntity book = bookRepository
                    .findByTitleIgnoreCase(bookDTO.title())
                    .orElseGet(() -> bookRepository.save(
                            bookConverter.toBookEntity(bookDTO)
                    ));

            entity.getBooks().add(book);
        });
    }

    private void removeBooks(AuthorEntity entity, List<Long> booksIDs) {

        if (Objects.isNull(booksIDs) || booksIDs.isEmpty()) {
            return;
        }

        var books = findBooksById(booksIDs);

        books.forEach(book -> {
            entity.getBooks().remove(book);
            book.getAuthors().remove(entity);
        });
    }


    public void deleteAuthorByName(String name) {
        repository.deleteByName(name);
    }

    public List<BookEntity> findBooksById(List<Long> id) {
        var books = bookRepository.findAllById(id);

        long distinctIdCount = id.stream().distinct().count();

        if (books.size() != distinctIdCount) {
            throw new RuntimeException(
                    "Um ou mais livros não foram encontrados"
            );
        }
        return books;
    }
}

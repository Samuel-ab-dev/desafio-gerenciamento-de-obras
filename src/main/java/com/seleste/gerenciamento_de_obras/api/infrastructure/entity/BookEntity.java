package com.seleste.gerenciamento_de_obras.api.infrastructure.entity;

import com.seleste.gerenciamento_de_obras.api.DTO.Response.AuthorOutDTO;
import com.seleste.gerenciamento_de_obras.api.business.converter.AuthorConverter;
import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.BookBeanValidation;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.Hibernate;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "BOOKS")
@BookBeanValidation
public class BookEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "TITLE", nullable = false)
    private String title;

    @Size(max = 240)
    @Column(name = "DESCRIPTION", length = 240)
    private String description;

    @Column(name = "PUBLICATION_DATE")
    private LocalDate publicationDate;

    @Column(name = "EXPOSITION_DATE")
    private LocalDate expositionDate;

    @ManyToMany(mappedBy = "books")
    @JoinTable(
            name = "AUTHOR_BOOKS",
            joinColumns = @JoinColumn(name = "AUTHOR_ID"),
            inverseJoinColumns = @JoinColumn(name = "BOOK_ID")
    )
    @ToString.Exclude
    @Builder.Default
    private Set<AuthorEntity> authors = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o))
            return false;
        var that = (BookEntity) o;

        return id != null && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Hibernate.getClass(this).hashCode();
    }
}

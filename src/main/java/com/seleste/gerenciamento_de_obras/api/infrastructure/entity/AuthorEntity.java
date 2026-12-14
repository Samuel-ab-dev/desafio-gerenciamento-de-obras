package com.seleste.gerenciamento_de_obras.api.infrastructure.entity;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.AuthorCountryValidation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.CpfAnnotation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.enums.BiologicalSexEnum;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "AUTHORS")
@AuthorCountryValidation
public class AuthorEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NAME", nullable = false)
    private String name;

    @Column(name = "SEX")
    private BiologicalSexEnum biologicalSex;

    @Column(name = "EMAIL", unique = true)
    private String email;

    @Column(name = "BIRTHDAY_DATE")
    private LocalDate birthday;

    @Column(name = "HOME_COUNTRY", nullable = false)
    private String country;

    @CpfAnnotation
    @Column(name = "CPF")
    private String cpf;

    @ManyToMany
    @JoinTable(name = "AUTHOR_BOOKS",
            joinColumns = @JoinColumn(name = "AUTHOR_ID"),
            inverseJoinColumns = @JoinColumn(name = "BOOK_ID"))
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<BookEntity> books;
}

package com.seleste.gerenciamento_de_obras.api.infrastructure.entity;

import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.AuthorCountryValidation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.annotations.CpfAnnotation;
import com.seleste.gerenciamento_de_obras.api.infrastructure.enums.BiologicalSexEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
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

    @NotBlank
    @Column(name = "NAME", nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "SEX")
    private BiologicalSexEnum biologicalSex;

    @NotBlank
    @Email
    @Column(name = "EMAIL", nullable = false, unique = true)
    private String email;

    @Column(name = "BIRTHDAY_DATE")
    @PastOrPresent
    private LocalDate birthday;

    @NotBlank
    @Size(min = 2, max = 2)
    @Pattern(regexp = "^[A-Z]{2}$")
    @Column(name = "HOME_COUNTRY", nullable = false)
    private String country;

    @CpfAnnotation
    @Column(name = "CPF", unique = true)
    private String cpf;

    @ManyToMany
    @JoinTable(name = "AUTHOR_BOOKS",
            joinColumns = @JoinColumn(name = "AUTHOR_ID"),
            inverseJoinColumns = @JoinColumn(name = "BOOK_ID"))
    @ToString.Exclude
    private Set<BookEntity> books;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o))
            return false;
        var that = (AuthorEntity) o;

        return id != null && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Hibernate.getClass(this).hashCode();
    }
}

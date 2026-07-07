package com.lp.lmsv2.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "books")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue
    private Long id;

    @Column(
            nullable = false
    )
    private String title;

    @Column(
            nullable = false,
            unique = true
    )
    private String isbn;

    @ManyToOne
    @JoinColumn(
            name = "author_id"
    )
    private Author author;

    @ManyToOne
    @JoinColumn(
            name = "category_id"
    )
    private Category category;

    @JsonIgnore
    @ManyToMany(mappedBy = "borrowedBooks")
    private List<Borrower> borrowers;

}

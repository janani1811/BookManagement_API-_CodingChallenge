package com.hexaware.codingchallenge.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import lombok.*;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    private String isbn;
    private String title;
    private String author;
    private int publicationYear;
    
}
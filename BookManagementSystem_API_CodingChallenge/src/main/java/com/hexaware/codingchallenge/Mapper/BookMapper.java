package com.hexaware.codingchallenge.Mapper;

import com.hexaware.codingchallenge.Entity.Book;
import com.hexaware.codingchallenge.dto.BookDTO;

public class BookMapper {

    //DTO → Entity
    public static Book toEntity(BookDTO dto) {
        if (dto == null) 
        	return null;

        Book book = new Book();
        book.setIsbn(dto.getIsbn());
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPublicationYear(dto.getPublicationYear());

        return book;
    }

    //Entity → DTO
    public static BookDTO toDTO(Book book) {
        if (book == null) 
        	return null;

        BookDTO dto = new BookDTO();
        dto.setIsbn(book.getIsbn());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPublicationYear(book.getPublicationYear());

        return dto;
    }
}
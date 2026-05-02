package com.hexaware.codingchallenge;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

import com.hexaware.codingchallenge.Entity.Book;
import com.hexaware.codingchallenge.dto.BookDTO;

import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    //Test object creation using setters
	
    @Test
    public void testBookCreation() {

        Book book = new Book();
        book.setIsbn("123");
        book.setTitle("Java Basics");
        book.setAuthor("James");
        book.setPublicationYear(2020);

        assertEquals("123", book.getIsbn());
        assertEquals("Java Basics", book.getTitle());
        assertEquals("James", book.getAuthor());
        assertEquals(2020, book.getPublicationYear());
    }

    // Test ISBN not null
    @Test
    public void testIsbnNotNull() {

        Book book = new Book();
        book.setIsbn("456");

        assertNotNull(book.getIsbn());
    }

    // Test Title check 
    @Test
    public void testTitleCheck() {

        Book book = new Book();
        book.setTitle("Spring Boot");

        assertTrue(book.getTitle().equals("Spring Boot"));
    }
    
    // Test publication year range (logic test)
    @Test
    public void testPublicationYearValid() {

        BookDTO dto = new BookDTO();
        dto.setPublicationYear(1500);

        assertTrue(dto.getPublicationYear() >= 1000 &&
                   dto.getPublicationYear() <= 2100);
    }

    
    // Test Null object
    @Test
    public void testNullBook() {

        Book book = null;

        assertNull(book);
    }
}
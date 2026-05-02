package com.hexaware.codingchallenge.Service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hexaware.codingchallenge.Entity.Book;
import com.hexaware.codingchallenge.Exception.BookNotFoundException;
import com.hexaware.codingchallenge.Repository.BookRepository;
import com.hexaware.codingchallenge.dto.BookDTO;
import com.hexaware.codingchallenge.Mapper.BookMapper;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public BookDTO addBook(BookDTO dto) {
        return BookMapper.toDTO(repo.save(BookMapper.toEntity(dto)));
    }

    public List<BookDTO> getAllBooks() {
        return repo.findAll()
                .stream()
                .map(BookMapper::toDTO)
                .toList();
    }

    public BookDTO getBook(String isbn) {
        Book book = repo.findById(isbn)
                .orElseThrow(() -> new BookNotFoundException("Book not found"));

        return BookMapper.toDTO(book);
    }

   
    public BookDTO updateBook(String isbn, BookDTO dto) {
        Book book = repo.findById(isbn)
                .orElseThrow(() -> new BookNotFoundException("Book not found with ISBN: " + isbn));

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPublicationYear(dto.getPublicationYear());

        return BookMapper.toDTO(repo.save(book));
    }
   
    public void deleteBook(String isbn) {
        Book book = repo.findById(isbn)
                .orElseThrow(() ->
                        new BookNotFoundException("Book not found with ISBN: " + isbn));

        repo.delete(book);
    }
}
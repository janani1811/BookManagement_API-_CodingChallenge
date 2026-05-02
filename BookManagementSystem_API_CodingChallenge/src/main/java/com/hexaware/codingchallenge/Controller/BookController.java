package com.hexaware.codingchallenge.Controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import com.hexaware.codingchallenge.Response.ApiResponse;
import com.hexaware.codingchallenge.Service.BookService;
import com.hexaware.codingchallenge.dto.BookDTO;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public ApiResponse<BookDTO> addBook(@Valid @RequestBody BookDTO dto)
    {
        BookDTO saved = service.addBook(dto);
        return new ApiResponse<>(true, "Book added successfully", 201, saved);
    }

    
    @GetMapping("/all")
    public ApiResponse<List<BookDTO>> getAllBooks() 
    {
        return new ApiResponse<>(true, "Books fetched successfully", 200,service.getAllBooks());
    }

    @GetMapping("/search/{isbn}")
    public ApiResponse<BookDTO> getBook(@PathVariable String isbn) 
    {
        return new ApiResponse<>(true, "Book fetched successfully", 200,service.getBook(isbn));
    }

    @PutMapping("/update/{isbn}")
    public ApiResponse<BookDTO> updateBook(@PathVariable String isbn, @Valid @RequestBody BookDTO dto) 
    {

        BookDTO updated = service.updateBook(isbn, dto);
        return new ApiResponse<>(true, "Book updated successfully", 200, updated);
    }

    @DeleteMapping("/delete/{isbn}")
    public ApiResponse<String> deleteBook(@PathVariable String isbn) 
    {
        service.deleteBook(isbn);
        return new ApiResponse<>(true, "Book deleted successfully", 200, null);
    }
}
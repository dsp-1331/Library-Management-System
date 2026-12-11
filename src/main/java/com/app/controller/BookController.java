package com.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.dtos.BookRequestDTO;
import com.app.entities.Book;
import com.app.enums.BookCategory;
import com.app.services.LibraryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor

public class BookController {
	private final LibraryService libraryService;
	

    // 2. Add a new book
    // POST /api/books
    @PostMapping
    public ResponseEntity<Book> addBook(@Valid @RequestBody BookRequestDTO bookRequestDTO) {
        Book createdBook = libraryService.addNewBook(bookRequestDTO);
        return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }

    // 3. List all available books by category
    // GET /api/books/available?category=TECHNOLOGY
    @GetMapping("/available")
    public ResponseEntity<List<Book>> getAvailableBooksByCategory(@RequestParam BookCategory category) {
        return ResponseEntity.ok(libraryService.getAvailableBooksByCategory(category));
    }
}

package com.app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.dtos.PriceUpdateDTO;
import com.app.entities.Book;
import com.app.entities.Publisher;
import com.app.services.LibraryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/publishers")
@RequiredArgsConstructor
public class PublisherController {
	private final LibraryService libraryService;
	
	// 1. List all publishers by country
    // GET /api/publishers?country=USA
    @GetMapping
    public ResponseEntity<List<Publisher>> getPublishersByCountry(@RequestParam String country) {
        return ResponseEntity.ok(libraryService.getPublishersByCountry(country));
    }
    
 // 4. Delete all out-of-stock books of a specific publisher
    // DELETE /api/publishers/{publisherId}/books/out-of-stock
    @DeleteMapping("/{publisherId}/books/out-of-stock")
    public ResponseEntity<Map<String, String>> deleteOutOfStockBooks(@PathVariable Long publisherId) {
        int deletedCount = libraryService.deleteOutOfStockBooksByPublisher(publisherId);
        return ResponseEntity.ok(Map.of(
                "message", "Successfully deleted " + deletedCount + " out-of-stock book(s) for publisher ID " + publisherId
        ));
    }

    // 5. Update book price by publisher and book title
    // PATCH /api/publishers/{publisherId}/books/price?title=Clean Code
    @PatchMapping("/{publisherId}/books/price")
    public ResponseEntity<Book> updateBookPrice(
            @PathVariable Long publisherId,
            @RequestParam String title,
            @Valid @RequestBody PriceUpdateDTO priceUpdateDTO) {
        Book updatedBook = libraryService.updateBookPrice(publisherId, title, priceUpdateDTO.getPrice());
        return ResponseEntity.ok(updatedBook);
    }

}

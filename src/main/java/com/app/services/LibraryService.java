package com.app.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.custom_exceptions.ResourceNotFoundException;
import com.app.dtos.BookRequestDTO;
import com.app.entities.Book;
import com.app.entities.Publisher;
import com.app.enums.BookCategory;
import com.app.enums.BookStatus;
import com.app.repositories.BookRepository;
import com.app.repositories.PublisherRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class LibraryService {
	private final PublisherRepository publisherRepository;
	private final BookRepository bookRepository;
	
	//1. List all publishers by country
	 public List<Publisher> getPublishersByCountry(String country) {
	        List<Publisher> publishers = publisherRepository.findByCountryIgnoreCase(country);
	        if (publishers.isEmpty()) {
	            throw new ResourceNotFoundException("No publishers found in country: " + country);
	        }
	        return publishers;
	    }
	 
	// 2. Add a new book
	    @Transactional
	    public Book addNewBook(BookRequestDTO dto) {
	        Publisher publisher = publisherRepository.findById(dto.getPublisherId())
	                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with ID: " + dto.getPublisherId()));

	        Book book = new Book();
	        book.setTitle(dto.getTitle());
	        book.setAuthor(dto.getAuthor());
	        book.setPrice(dto.getPrice());
	        book.setCategory(dto.getCategory());
	        book.setPublishedDate(dto.getPublishedDate());
	        book.setStatus(dto.getStatus());
	        book.setPublisher(publisher);

	        return bookRepository.save(book);
	    }
	
	    // 3. List all available books by category
	    public List<Book> getAvailableBooksByCategory(BookCategory category) {
	        List<Book> books = bookRepository.findByCategoryAndStatus(category, BookStatus.AVAILABLE);
	        if (books.isEmpty()) {
	            throw new ResourceNotFoundException("No available books found in category: " + category);
	        }
	        return books;
	    }
	    
	 // 4. Delete all out-of-stock books of a specific publisher
	    @Transactional
	    public int deleteOutOfStockBooksByPublisher(Long publisherId) {
	        if (!publisherRepository.existsById(publisherId)) {
	            throw new ResourceNotFoundException("Publisher not found with ID: " + publisherId);
	        }
	        List<Book> outOfStockBooks = bookRepository.findByPublisherIdAndStatus(publisherId, BookStatus.OUT_OF_STOCK);
	        if (outOfStockBooks.isEmpty()) {
	            throw new ResourceNotFoundException("No out-of-stock books found for publisher ID: " + publisherId);
	        }
	        bookRepository.deleteAll(outOfStockBooks);
	        return outOfStockBooks.size();
	    }
	    
	 // 5. Update book price by publisher and book title
	    @Transactional
	    public Book updateBookPrice(Long publisherId, String title, Double newPrice) {
	        if (!publisherRepository.existsById(publisherId)) {
	            throw new ResourceNotFoundException("Publisher not found with ID: " + publisherId);
	        }
	        Book book = bookRepository.findByPublisherIdAndTitleIgnoreCase(publisherId, title)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Book '" + title + "' not found for publisher ID: " + publisherId));

	        book.setPrice(newPrice);
	        return bookRepository.save(book);
	    }

}

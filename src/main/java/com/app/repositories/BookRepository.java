package com.app.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entities.Book;
import com.app.enums.BookCategory;
import com.app.enums.BookStatus;

public interface BookRepository extends JpaRepository<Book, Long>{
	List<Book> findByCategoryAndStatus(BookCategory category, BookStatus status);
	List<Book> findByPublisherIdAndStatus(Long publisherId, BookStatus status);
    
    Optional<Book> findByPublisherIdAndTitleIgnoreCase(Long publisherId, String title);


}

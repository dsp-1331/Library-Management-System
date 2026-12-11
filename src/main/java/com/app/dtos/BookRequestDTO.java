package com.app.dtos;

import java.time.LocalDate;

import com.app.enums.BookCategory;
import com.app.enums.BookStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter  @NoArgsConstructor @AllArgsConstructor

public class BookRequestDTO {
	 @NotBlank(message = "Title is required")
	    private String title;

	    @NotBlank(message = "Author is required")
	    private String author;

	    @NotNull(message = "Price is required")
	    @Positive(message = "Price must be greater than zero")
	    private Double price;

	    @NotNull(message = "Category is required")
	    private BookCategory category;

	    @NotNull(message = "Published date is required")
	    private LocalDate publishedDate;

	    @NotNull(message = "Status is required")
	    private BookStatus status;

	    @NotNull(message = "Publisher ID is required")
	    private Long publisherId;
}

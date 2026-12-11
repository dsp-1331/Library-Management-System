package com.app.entities;

import java.time.LocalDate;

import org.hibernate.annotations.ManyToAny;

import com.app.enums.BookCategory;
import com.app.enums.BookStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="books")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String title;
	
	@Column(nullable = false)
	private String author;
	
	@Column(nullable = false)
	private Double price;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private BookCategory category;
	
	@Column(name = "published_date", nullable = false)
	private LocalDate publishedDate;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private BookStatus status;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="publisher_id" , nullable = false)
	private Publisher publisher;
	
	

}

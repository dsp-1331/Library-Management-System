package com.app.entities;

import java.time.LocalDate;

import com.app.enums.PublisherType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name= "publishers")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Publisher {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true)
	private String name;
	
	@Column(nullable = false, unique = true)
	private String email;
	
	@Column(nullable = false)
	private String country;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "publisher_type" , nullable = false)
	private PublisherType publisherType;
	
	@Column(name = "established_date", nullable = false)
	private LocalDate establishedDate;
	
	
	
}

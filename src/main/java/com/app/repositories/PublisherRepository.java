package com.app.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entities.Publisher;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {
	List<Publisher> findByCountryIgnoreCase(String country);

}

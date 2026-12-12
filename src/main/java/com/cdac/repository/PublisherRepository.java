package com.cdac.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cdac.entity.Publisher;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {
	
}

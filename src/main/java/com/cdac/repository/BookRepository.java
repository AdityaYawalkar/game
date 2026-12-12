package com.cdac.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cdac.dto.BookResDTO;
import com.cdac.entity.Book;
import com.cdac.enums.Status;

@Repository
public interface BookRepository extends JpaRepository<Book, Long>{
	
	@Query("select new com.cdac.dto.BookResDTO(b.id,b.title,b.author,b.price,b.category,b.publisher.id,b.publisher.name,b.status) from Book b where b.status=:status")
	List<BookResDTO> getAvailableBook(Status status);


}

package com.cdac.service;

import java.util.List;

import com.cdac.dto.BookResDTO;
import com.cdac.entity.Book;

public interface BookService {
	public List<BookResDTO> getAvailableBook();

	public Book addBook(Book book);

	public void deleteBookById(Long id);
	
	public Book updateBook(Long id,Book book);

	public List<Book> getAllBook();
}

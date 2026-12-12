package com.cdac.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cdac.dto.BookResDTO;
import com.cdac.entity.Book;
import com.cdac.enums.Status;
import com.cdac.repository.BookRepository;
import com.cdac.repository.PublisherRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BookServiceImpl implements BookService{
	private final PublisherRepository publisherRepository;
	private final BookRepository bookRepository;
	//private final ModelMapper mapper;

	public List getAvailableBook() {
		return bookRepository.getAvailableBook(Status.AVAILABLE);
	}

	@Override
	@Transactional(readOnly = false)
	public Book addBook(Book book) {
		// TODO Auto-generated method stub
		bookRepository.save(book);
		return book;
	}

	@Override
	@Transactional
	public void deleteBookById(Long id) {
		Book book = bookRepository.findById(id).orElseThrow(()->new RuntimeException("Book Not Found"));
		bookRepository.delete(book);
	}

	@Override
	@Transactional
	public Book updateBook(Long id, Book book) {
		// TODO Auto-generated method stub
		Book existingBook = bookRepository.findById(id).orElseThrow(()->new RuntimeException("Book not found"));
		
		existingBook.setTitle(book.getTitle());
		existingBook.setAuthor(book.getAuthor());
	    existingBook.setPrice(book.getPrice());
	    existingBook.setCategory(book.getCategory());
	    existingBook.setPublishedDate(book.getPublishedDate());
	    existingBook.setStatus(book.getStatus());
	    existingBook.setPublisher(book.getPublisher());
	    
	    return bookRepository.save(existingBook);
		
	}

	@Override
	public List<Book> getAllBook() {
		// TODO Auto-generated method stub
		
		return bookRepository.findAll();
	}
	
}

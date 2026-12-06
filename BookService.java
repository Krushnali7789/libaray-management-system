package edu.library_management_system.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import edu.library_management_system.dto.UpdatedBookPriceDto;
import edu.library_management_system.dto.request.BookRequestDto;
import edu.library_management_system.dto.response.BookResponseDto;

public interface BookService {
	public BookResponseDto getBookById(int id);
	
	public List<BookResponseDto>getAllBooks();
	
	public BookResponseDto getBookByTitleAndAuthor(String title,String author);
	
	public List<BookResponseDto>getBookByPrice(double price);
	
//	pagination
	public Page<BookResponseDto>getBooks(Pageable p);
	
	public BookResponseDto addBook(BookRequestDto dto);
	
	public BookResponseDto updateBook(int id,BookRequestDto dto);
	
	public BookResponseDto updateBookPrice(int id,UpdatedBookPriceDto dto   );
	
	
     public void deleteBook(int id);
}

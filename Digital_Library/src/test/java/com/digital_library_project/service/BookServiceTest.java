package com.digital_library_project.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.digital_library_project.Entity.Books;
import com.digital_library_project.repository.Book_Repository;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {
	@Mock
	private Book_Repository book_repo;
	@InjectMocks
	private Book_Service book_service;
	
	@Test
	public  void addBooksTest() {
		System.out.println("my first test");
		Books book =new Books();
		book.setBid(101);
		book.setBname("Data science");
		book.setBauthor("rohit sharma");
		book.setBpublicationyear("2006");
		book.setBtype("computer science");
		Mockito.when(book_repo.save(book)).thenReturn(book);
		Books theBook =book_service.addBooks(book);
		Assertions.assertEquals(theBook.getBid(),book.getBid());
		Assertions.assertTrue(theBook.getBid()==101);		
		
		
	}

}

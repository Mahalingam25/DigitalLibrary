package com.digital_library_project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digital_library_project.Entity.Books;
import com.digital_library_project.repository.Book_Repository;

@Service
public class Book_Service {
	@Autowired
	private Book_Repository book_repos;
	public Books addBooks(Books book) {
		return book_repos.save(book);
	}
	
	
	public List<Books> getAllBooks() {
		return book_repos.findAll();
	}
	
	public Optional<Books> getSingleData(int id){
		return book_repos.findById(id);
	}
	
	public Books updateBook(int id,Books book) {
		Optional<Books> theBook=book_repos.findById(id);
		Books newBook=theBook.get();
		newBook.setBname(book.getBname());
		newBook.setBauthor(book.getBauthor());
		newBook.setBpublicationyear(book.getBpublicationyear());
		newBook.setBtype(book.getBtype());
		return book_repos.save(newBook);
	}
	
	public void deleteBook(int id) {
		 book_repos.deleteById(id);
	}
	public List<Books> searchBooks(String Keywords){
		
		return book_repos.searchBooks(Keywords);
	}
	
	public List<Books> findByBtype(String btype){
		return book_repos.findByBtype(btype);
	}
	 public List<Books> sortByBname(){
		 return book_repos.findAllByOrderByBnameAsc();
	 }
	 public List<Books> sortByBauthor(){
		 return book_repos.findAllByOrderByBauthorAsc();
	 } 
	 public List<Books> sortByBpublicationyear(){
		 return book_repos.findAllByOrderByBpublicationyearAsc();
	 }
	
	

}

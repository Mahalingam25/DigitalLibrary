package com.digital_library_project.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digital_library_project.Entity.Books;
import com.digital_library_project.service.Book_Service;

@RestController
@RequestMapping("/books")
public class Book_Controller {
	@Autowired
	private Book_Service book_service;
	@PostMapping("/add")
	public Books saveBook(@RequestBody Books book) {
		return book_service.addBooks(book);
	}
	
	@GetMapping("/all")
	public List<Books> allBooks(){
		return book_service.getAllBooks();
	}
	@GetMapping("/one/{id}")
	public Optional<Books> getSingleBook(@PathVariable int id){
		return book_service.getSingleData(id);
	}
	
	@PutMapping("/update/{id}")
	public Books updateBook(@PathVariable int id,@RequestBody Books book) {
		  return book_service.updateBook(id,book);
		
	}
	@DeleteMapping("/delete/{id}")
	public void deleteBook(@PathVariable int id) {
		book_service.deleteBook(id);
	}
	@GetMapping("/search/{Keywords}")
	public List<Books> searchBooks(@PathVariable String Keywords){
		return book_service.searchBooks(Keywords);
	}
	@GetMapping("/filter/{btype}")
	public List<Books> findByBtype(@PathVariable String btype){
		return book_service.findByBtype(btype);
	}
	@GetMapping("/sortByBname")
	
	public List<Books> sortByBname(){
		return book_service.sortByBname();
	}
	@GetMapping("/sortByBauthor")
	public List<Books> sortByBauthor(){
		return book_service.sortByBauthor();
	}
	@GetMapping("/sortByBpublicationyear")
	public List<Books> sortByBpublicationyear(){
		return book_service.sortByBpublicationyear();
	}

}

package com.digital_library_project.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.digital_library_project.Entity.Borrow;
import com.digital_library_project.service.Borrow_Service;

@RestController
@RequestMapping("/borrow")
public class Borrow_Controller {
	@Autowired
	private Borrow_Service borrow_service;
	@PostMapping("/borrowBook")
	public Borrow borrowBook(@RequestParam int bid,@RequestParam int uid) {
		  return borrow_service.borrowBook(uid, bid);
	}
	@PutMapping("/returnBook")
	public Borrow returnBook(@RequestParam int borrow_id) {
		return borrow_service.returnBook(borrow_id);
	}
	
	

}

package com.digital_library_project.service;


import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digital_library_project.Entity.Books;
import com.digital_library_project.Entity.Borrow;
import com.digital_library_project.Entity.User;
import com.digital_library_project.repository.Book_Repository;
import com.digital_library_project.repository.Borrow_Repository;
import com.digital_library_project.repository.User_Repository;

@Service
public class Borrow_Service {
	  @Autowired
      private Book_Repository book_repo;
	  @Autowired
      private User_Repository user_repo;
	  @Autowired
      private Borrow_Repository borrow_repo;
      public Borrow borrowBook(int uid,int bid ) {
    	  User user=user_repo.findById(uid).orElseThrow(()-> new RuntimeException("user not found"));
    	  Books book=book_repo.findById(bid).orElseThrow(()-> new RuntimeException("book not found"));
    	  Borrow borrow=new Borrow();
    	  borrow.setBook(book);
    	  borrow.setUser(user);
    	  borrow.setBorrowdate(new Date());
    	  return borrow_repo.save(borrow);
      }
      public Borrow returnBook(int borrow_id) {
    	  Borrow borrow=borrow_repo.findById(borrow_id).orElseThrow(()-> new RuntimeException("borrow record not found"));
    	  borrow.setReturndate(new Date());
    	  return borrow_repo.save(borrow);
      }
}

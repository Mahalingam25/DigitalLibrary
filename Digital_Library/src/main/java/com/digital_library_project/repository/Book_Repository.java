package com.digital_library_project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.digital_library_project.Entity.Books;

public interface Book_Repository extends JpaRepository<Books,Integer> {
	@Query("SELECT b from Books b WHERE b.bname LIKE %:Keywords% OR b.btype LIKE %:Keywords% OR b.bauthor LIKE %:Keywords%")
	List<Books> SearchBooks(@Param("Keywords") String Keywords);
	
	List<Books> findByBtype(String btype);
	List<Books> findAllByOrderByBnameAsc();
	List<Books> findAllByOrderByBauthorAsc();
	List<Books> findAllByOrderByBpublicationyearAsc();
	
	
	
	

}

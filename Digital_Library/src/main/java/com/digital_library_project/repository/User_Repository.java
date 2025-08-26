package com.digital_library_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.digital_library_project.Entity.User;
@Repository
public interface User_Repository extends JpaRepository<User,Integer> {
	

}

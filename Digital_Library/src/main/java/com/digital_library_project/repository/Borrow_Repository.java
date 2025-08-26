package com.digital_library_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.digital_library_project.Entity.Borrow;

@Repository
public interface Borrow_Repository extends JpaRepository <Borrow,Integer>{

}

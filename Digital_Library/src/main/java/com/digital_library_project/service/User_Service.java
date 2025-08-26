package com.digital_library_project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digital_library_project.Entity.User;
import com.digital_library_project.repository.User_Repository;

@Service
public class User_Service {
    @Autowired
    private User_Repository user_repo;
    
    public User addUser(User user) {
    	return user_repo.save(user);
    }
    public List<User> fetchAll(){
    	return user_repo.findAll();
    }
    public Optional<User> findUserById(int id){
    	return user_repo.findById(id);
    }
    public User updateById(int id,User user) {
    	Optional<User> theUser=user_repo.findById(id);
    	User newUser=theUser.get();
    	newUser.setUname(user.getUname());
    	newUser.setUemail(user.getUemail());
    	return user_repo.save(newUser);
    }
    public void deleteUserById(int id) {
    	
    	user_repo.deleteById(id);
    }
    
}

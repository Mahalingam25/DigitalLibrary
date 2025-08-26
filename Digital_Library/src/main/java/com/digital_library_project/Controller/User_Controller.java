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

import com.digital_library_project.Entity.User;
import com.digital_library_project.service.User_Service;

@RestController
@RequestMapping("/user")
public class User_Controller {
      @Autowired
      private User_Service user_service;
      @PostMapping("/add")
       public User addUser(@RequestBody User user) {
    	   return user_service.addUser(user);
       }
      @GetMapping("/fetchAll")
      public List<User> fetchAll(){
    	  return user_service.fetchAll();
      }
      @GetMapping("/find/{id}")
       public Optional<User> findUserById(@PathVariable int id){
    	   return user_service.findUserById(id);
       }
      @PutMapping("/update/{id}")
      public User updateById(@PathVariable int id,@RequestBody User user) {
    	  return user_service.updateById(id, user);
      }
      
      @DeleteMapping("/delete/{id}")
      public void deleteUserById(@PathVariable int id) {
    	   user_service.deleteUserById(id);
      }
}

package com.jwt.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwt.Entity.User;
import com.jwt.dto.UserCreateRequest;
import com.jwt.service.UserServiceClass;

@RestController
@RequestMapping("/api")
public class HomeController{

	 
     @Autowired
      private UserServiceClass  userSerc;


    @GetMapping("/user")
    public List<User> name(){
    	System.out.println("home controller");
         return  userSerc.getUserList();
    }

     @GetMapping("/home")
    public String  show(){
        return " I have testing  jwt concept";
    }
     
     
     @PostMapping("/create-user")
     public User createUser(@RequestBody UserCreateRequest request) {
         System.out.println("Calling the createUser Method...");
         return this.userSerc.createUser(request);
     }

     
     
     @DeleteMapping("/delete-user/{id}")
     public Map<Boolean, String> deleteUserByPath(@PathVariable String id) {
         return this.userSerc.deleteUser(id); 
     
     }
     @PutMapping("/update-user/{id}")
     public Map<Boolean, String> updateUser(
             @PathVariable String id,
             @RequestBody UserCreateRequest request) { 

         User tempUser = new User();
         tempUser.setUsername(request.getUsername());
         tempUser.setEmail(request.getEmail());
         tempUser.setPassword(request.getPassword());

         // Call service method
         return this.userSerc.updateUser(id, tempUser, request.getRoleNames());
     }
   
     }



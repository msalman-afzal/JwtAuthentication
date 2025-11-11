package com.jwt.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jwt.RepositoryClass;
import com.jwt.RoleRepsoitory;
import com.jwt.Entity.Role;
import com.jwt.Entity.User;
import com.jwt.auth.controller.jwtAuthController;
import com.jwt.dto.UserCreateRequest;

@Service
public class UserServiceClass {

	
	@Autowired
	private RepositoryClass repository;
	
	@Autowired
	private PasswordEncoder encoder;
	
	@Autowired
	 private RoleRepsoitory roleRepsoitory;
	



       public List<User> getUserList(){
          return repository.findAll();
       }
       
       
       
       
       public User createUser(UserCreateRequest request) {
    	    User user = new User();
    	    user.setUserId(UUID.randomUUID().toString());
    	    user.setUsername(request.getUsername());
    	    user.setEmail(request.getEmail());
    	    user.setPassword(encoder.encode(request.getPassword()));

    	    // ✅ Automatically create or fetch roles
    	    Set<Role> roles = new HashSet<>();

    	    for (String roleName : request.getRoleNames()) {
    	        Role role = roleRepsoitory.findByRoleName(roleName)
    	                .orElseGet(() -> {
    	                    Role newRole = new Role();
    	                    newRole.setRoleName(roleName);
    	                    return roleRepsoitory.save(newRole); 
    	                });
    	        roles.add(role);
    	    }

    	    user.setRoles(roles);

    	    // ✅ Save user with roles
    	    return repository.save(user);
    	}



       
       
       
       
       
       /// user id 
       public Map<Boolean, String> deleteUser(String id) {
    	    Map<Boolean, String> map = new HashMap<>();

    	    Optional<User> optionalUser = this.repository.findById(id);

    	    if (optionalUser.isPresent()) {
    	        repository.deleteById(id);
    	        
    	        map.put(true, "User deleted successfully");
    	    } else {
    	        map.put(false, "User not found");
    	    }     	

    	    return map;
    	}
       
       
       public Map<Boolean, String> updateUser(String id, User updateUser, Set<String> newRoles) {
    	    Map<Boolean, String> map = new HashMap<>();

    	    Optional<User> existingUserOpt = this.repository.findById(id);

    	    if (existingUserOpt.isPresent()) {
    	        User existingUser = existingUserOpt.get();

    	        existingUser.setUsername(updateUser.getUsername());
    	        existingUser.setEmail(updateUser.getEmail());
    	        existingUser.setPassword(encoder.encode(updateUser.getPassword()));

    	        Set<Role> roles = new HashSet<>();
    	        for (String roleName : newRoles) {
    	            Role role = roleRepsoitory.findByRoleName(roleName)
    	                    .orElseGet(() -> {
    	                        Role newRole = new Role();
    	                        newRole.setRoleName(roleName);
    	                        return roleRepsoitory.save(newRole); 
    	                    });
    	            roles.add(role);
    	        }

    	        existingUser.setRoles(roles);

    	        // ✅ Save updated user
    	        this.repository.save(existingUser);

    	        map.put(true, "User and roles updated successfully!");
    	    } else {
    	        map.put(false, "User not found for the given ID!");
    	    }

    	    return map;
    	}

         }
        	 
  

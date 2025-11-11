package com.jwt;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jwt.Entity.User;

@Repository
public interface RepositoryClass  extends JpaRepository<User, String>{
	
	public Optional<User>  findByUsername(String username);
	
	  public Optional<User> findById(String id);
	  

	  
	    
	  
	  
}

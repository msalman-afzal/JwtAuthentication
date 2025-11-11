package com.jwt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jwt.RepositoryClass;

 @Service
public class CustomUserDeatilsService  implements UserDetailsService{
	 
	 @Autowired
	 private RepositoryClass repository;

	 @Override
	 public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		 
	     return this.repository.findByUsername(username)
	             .orElseThrow(() -> new UsernameNotFoundException("User not found with UserName: " + username));
	 }
	}


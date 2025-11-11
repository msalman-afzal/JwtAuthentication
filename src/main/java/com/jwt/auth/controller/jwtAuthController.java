package com.jwt.auth.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwt.response_request_token.JwtRequest;
import com.jwt.response_request_token.JwtRespone;
import com.jwt.security_class.JwtHelperClass;

@RestController
@RequestMapping("/auth")
public class jwtAuthController {

     @Autowired
    private UserDetailsService  userDetailsService;
      @Autowired
     private JwtHelperClass jwtHealper;

      @Autowired
    private AuthenticationManager manager;
      
      
      

       @PostMapping("/login")
       public ResponseEntity<JwtRespone> login(@RequestBody JwtRequest request) {

           System.out.println("first calling the auth controller ");

           this.doAuthenticate(request.getUsername(), request.getPassword());
 
              System.out.println("return this login method ");

           UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
           System.out.println(" load bye user......");
           String token = this.jwtHealper.generateToken(userDetails);
           JwtRespone response = JwtRespone.builder()
                   .jwttoken(token)
                   .username(userDetails.getUsername()).build();
           
           return new ResponseEntity<>(response, HttpStatus.CREATED);
       }
       
       
    
       
       

    private void doAuthenticate(String username, String password) {
    	
    	System.out.println("After calling  the doAuthenticate method ");

        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, password);
        try {
            manager.authenticate(authentication);
              System.out.println("end this do Authenticate ");

        } catch (BadCredentialsException e) {
            throw new BadCredentialsException(" Invalid Username or Password  !!");
        }

      
        
        
        
    }
}

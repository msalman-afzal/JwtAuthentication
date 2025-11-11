package com.jwt.security_class;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

 @Component
public class JwtAuthenticateFilter extends OncePerRequestFilter {

    private Logger logger = LoggerFactory.getLogger(OncePerRequestFilter.class);
    
    

     @Autowired
     private JwtHelperClass  jwtHelper;

      @Autowired
     private UserDetailsService userServ;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        System.out.println("calling the jwt authenticate filter class ");

              String header = request.getHeader("Authorization");
        logger.info(" Basic Header values :  {}", header);

        String username = null;
        String token = null;

        if (header != null && header.startsWith("Bearer "))  {
             token = header.substring(7);

              try {
                   username=  this.jwtHelper.getUsernameFromToken(token);


              }

              catch (IllegalArgumentException e) {
                  logger.info("Illegal Argument while fetching the username ");

              }
              catch (ExpiredJwtException e) {
                  logger.info("Given jwt token is expired !!");
                  e.printStackTrace();

              }
              catch (MalformedJwtException e) {
                  logger.info("Some changed has done in token !! Invalid Token");
                  e.printStackTrace();

              }
              catch (Exception e) {
                  e.printStackTrace();

              }

             }
        
        else {
            System.out.println("Invalid header values");
        }
        
        if(username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails  = this.userServ.loadUserByUsername(username);
              Boolean validToken =  this.jwtHelper.validateToken(token,userDetails);

           if (validToken) {

               //set the authentication
               UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
               authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
               SecurityContextHolder.getContext().setAuthentication(authentication);
               
               System.out.println("end this  jwt filter class ");



           }
           else {
               logger.info("Username or Authorities are  Not Found");
           }


        }

        filterChain.doFilter(request, response);
           }



}

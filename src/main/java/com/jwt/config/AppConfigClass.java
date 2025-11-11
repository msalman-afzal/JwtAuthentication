package com.jwt.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.jwt.security_class.JwtAuthenticateFilter;
import com.jwt.security_class.jwtEnterPoint;

@Configuration
public class AppConfigClass {
	 
	 @Autowired
	 public UserDetailsService detailsService;

    @Autowired
    private jwtEnterPoint point;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticateFilter filter) throws Exception {
     
    	 System.out.println(" First time calling ths config class ");
        http.csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
        		
                // Login sab ke liye open
                .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
                
                // User create sirf ROLE_ADMIN ke liye
                .requestMatchers(HttpMethod.POST, "/user/create-user").hasAnyRole("ADMIN","USER")
               
                
                .requestMatchers(HttpMethod.DELETE,"/user/delete-user/*").hasRole("ADMIN")
                
                 .requestMatchers(HttpMethod.PUT, "/user/update-user/*").hasRole("ADMIN")
                // /user/home sirf ROLE_USER dekh sakta hai
                .requestMatchers(HttpMethod.GET, "/user/home").hasRole("USER")
                
                // /user/name sirf ROLE_ADMIN dekh sakta hai
                .requestMatchers(HttpMethod.GET, "/api/user").hasAnyRole("ADMIN","USER")
                
                // baki sab authenticate hona chahiye
                .anyRequest().authenticated()
                )
                .exceptionHandling(ex -> ex.authenticationEntryPoint(point))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

//    @Bean
//    public UserDetailsService userDetailsService() {
//    	 System.out.println("calling this second bean ");
//        UserDetails user = User.builder()
//                .username("zubair")
//                .password(passwordEncoder().encode("zubair"))
//                .build();
//        return new InMemoryUserDetailsManager(user);
//    }

    
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
    	DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
    	  provider.setUserDetailsService(detailsService);
    	  provider.setPasswordEncoder( passwordEncoder());
    	 return provider;
    	
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
    	System.out.println("caliing this third class pasword encoder");
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
    	System.out.println("calling this authenticate manager class ");
        return config.getAuthenticationManager();
    }
}

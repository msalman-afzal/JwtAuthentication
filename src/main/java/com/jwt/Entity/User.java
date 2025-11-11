package com.jwt.Entity;


import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Setter
@Entity
@Table(name = "User")
public class User implements UserDetails{

  
	@Id
    private  String userId;
	private String username;
	private String password;
	private String email;
	
	  
	  @ManyToMany(fetch = FetchType.EAGER ,cascade = {CascadeType.PERSIST,CascadeType.MERGE,CascadeType.REMOVE})
	  @JoinTable(
			   name = "user_roles",
			   joinColumns = @JoinColumn(name = "userId"),
			   inverseJoinColumns = @JoinColumn(name = "roleId")
			  
			  )
	  
	  @JsonManagedReference
	 private Set<Role> roles = new HashSet<>();


	  @Override
	  public Collection<? extends GrantedAuthority> getAuthorities() {
		  
		    Set<GrantedAuthority> authorites = new HashSet<>();
		     for(Role role : roles) {
		    	 
		    	  authorites.add(new SimpleGrantedAuthority(role.getRoleName()));
		    	 
//		    	  Basic Format With Create mannully Object
//		    	 SimpleGrantedAuthority  simpleGrantAuth = new SimpleGrantedAuthority(role.getRoleName());
//		    	 simpleGrantAuth.
//		    	  authorites.add(simpleGrantAuth);
		    	          
		    	          
 		     }
		  return authorites;
		  
		  
	  }
	
	

	
}

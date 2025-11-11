package com.jwt.Entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "Roles")
public class Role {
	
	 @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long roleId;
	 
	 private String roleName;
	 
	 
	     @ManyToMany(mappedBy = "roles")
		  @JsonBackReference
	    private Set<User> users = new HashSet<>();

}

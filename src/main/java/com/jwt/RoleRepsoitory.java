package com.jwt;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jwt.Entity.Role;


@Repository
public interface RoleRepsoitory   extends JpaRepository<Role, Long> {
	
	Optional<Role> findByRoleName(String roleName);
	
	

}

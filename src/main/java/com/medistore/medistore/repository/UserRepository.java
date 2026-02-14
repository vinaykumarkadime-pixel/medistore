package com.medistore.medistore.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.medistore.medistore.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	Optional<User>findByUsername(String username);

}

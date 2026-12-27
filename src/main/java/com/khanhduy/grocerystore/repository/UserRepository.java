package com.khanhduy.grocerystore.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.khanhduy.grocerystore.entity.User;


public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByUsername(String username);
}

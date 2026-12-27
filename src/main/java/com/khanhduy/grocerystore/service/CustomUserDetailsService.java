package com.khanhduy.grocerystore.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.khanhduy.grocerystore.entity.User;

public interface CustomUserDetailsService {
    
    User create(User user);

    UserDetailsService userDetailsService();
}

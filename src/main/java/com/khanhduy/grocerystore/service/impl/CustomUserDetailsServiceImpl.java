package com.khanhduy.grocerystore.service.impl;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.khanhduy.grocerystore.entity.User;
import com.khanhduy.grocerystore.exception.UsernameAlreadyExistsException;
import com.khanhduy.grocerystore.repository.UserRepository;
import com.khanhduy.grocerystore.service.CustomUserDetailsService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsServiceImpl implements CustomUserDetailsService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public User create(User user) {
        var opt = userRepository.findByUsername(user.getUsername());
        if (opt.isPresent()) {
            throw new UsernameAlreadyExistsException("Username đã tồn tại");
        }
        return userRepository.save(user);
    }

    @Override
    public UserDetailsService userDetailsService() {
        return this::getByUsername;
    }

    public User getByUsername(String username) {
        return userRepository.findByUsername(username).orElseThrow(
                () -> new UsernameNotFoundException("Username was not found"));
    }
}

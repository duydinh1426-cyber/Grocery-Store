package com.khanhduy.grocerystore.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.khanhduy.grocerystore.dto.authentication.AuthenticationDto;
import com.khanhduy.grocerystore.dto.authentication.LoginDto;
import com.khanhduy.grocerystore.dto.authentication.RefreshTokenDto;
import com.khanhduy.grocerystore.dto.authentication.RegisterDto;
import com.khanhduy.grocerystore.service.AuthenticationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    
    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationDto> register(@Valid @RequestBody RegisterDto registerDto) {
        AuthenticationDto dto = authenticationService.register(registerDto);
        return ResponseEntity.ok(dto);
    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthenticationDto> login(@Valid @RequestBody LoginDto loginDto) {
        AuthenticationDto dto = authenticationService.login(loginDto);
        return ResponseEntity.ok(dto);
    }
    
    @PostMapping("/refresh-token")
    public ResponseEntity<AuthenticationDto> refresh(@Valid @RequestBody RefreshTokenDto refreshTokenDto) {
        AuthenticationDto dto = authenticationService.refreshToken(refreshTokenDto);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/dev-token")
    @ConditionalOnProperty(name = "debug", havingValue = "true")
    public ResponseEntity<String> createDevToken(@RequestBody String username) {
        String devToken = authenticationService.createDevToken(username);
        return ResponseEntity.ok(devToken);
    }
    
}

package com.khanhduy.grocerystore.service.impl;

import com.khanhduy.grocerystore.config.JwtProperties;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.khanhduy.grocerystore.dto.authentication.AuthenticationDto;
import com.khanhduy.grocerystore.dto.authentication.LoginDto;
import com.khanhduy.grocerystore.dto.authentication.RefreshTokenDto;
import com.khanhduy.grocerystore.dto.authentication.RegisterDto;
import com.khanhduy.grocerystore.entity.User;
import com.khanhduy.grocerystore.entity.enums.Role;
import com.khanhduy.grocerystore.exception.AuthenticationException;
import com.khanhduy.grocerystore.service.AuthenticationService;
import com.khanhduy.grocerystore.service.CustomUserDetailsService;
import com.khanhduy.grocerystore.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthenticationSeviceImpl implements AuthenticationService {

    private final JwtProperties jwtProperties;
    private final PasswordEncoder passwordEncoder;
    private final CustomUserDetailsService customUserDetailsService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthenticationDto register(RegisterDto registerDto) {
        var user = User.builder()
                .username(registerDto.getUsername())
                .password(passwordEncoder.encode(registerDto.getPassword()))
                .name(registerDto.getName())
                .role(Role.OWNER)
                .build();

        customUserDetailsService.create(user);

        return createAuthenticationResponse(user);
    }

    @Override
    public AuthenticationDto login(LoginDto loginDto) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginDto.getUsername(),
                loginDto.getPassword()));

        var user = customUserDetailsService
                .userDetailsService()
                .loadUserByUsername(loginDto.getUsername());

        return createAuthenticationResponse((User) user);
    }

    private AuthenticationDto createAuthenticationResponse(User user) {
        String accessToken = jwtUtil.createAccessToken(user);
        String refreshToken = jwtUtil.createRefreshToken(user);

        return AuthenticationDto.builder()
                .id(user.getId())
                .name(user.getName())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .role(user.getRole().name())
                .expiresIn(jwtProperties.getExpirationSeconds())
                .build();
    }

    @Override
    public AuthenticationDto refreshToken(RefreshTokenDto refreshTokenDto) {
        String refreshToken = refreshTokenDto.getRefreshToken();

        if (!jwtUtil.isRefreshToken(refreshToken)) {
            throw new AuthenticationException("Invalid refresh token");
        }

        String username = jwtUtil.extractUsername(refreshToken);

        var userDetails = customUserDetailsService
                .userDetailsService()
                .loadUserByUsername(username);

        if (!jwtUtil.isTokenValid(refreshToken, userDetails)) {
            throw new AuthenticationException("Refresh token is expired or invalid");
        }
        return createAuthenticationResponse((User) userDetails);
    }

    @Override
    public String createDevToken(String username) {
        var userDetails = customUserDetailsService
                .userDetailsService()
                .loadUserByUsername(username);

        return jwtUtil.createDevToken(userDetails);
    }

}

package com.khanhduy.grocerystore.service;

import com.khanhduy.grocerystore.dto.authentication.AuthenticationDto;
import com.khanhduy.grocerystore.dto.authentication.LoginDto;
import com.khanhduy.grocerystore.dto.authentication.RefreshTokenDto;
import com.khanhduy.grocerystore.dto.authentication.RegisterDto;

public interface AuthenticationService {

    AuthenticationDto register(RegisterDto registerDto);

    AuthenticationDto login(LoginDto loginDto);

    AuthenticationDto refreshToken(RefreshTokenDto refreshTokenDto);

    String createDevToken(String username);
}

package com.devkh.onlinestore.api.auth;

import com.devkh.onlinestore.api.auth.web.LoginDto;
import com.devkh.onlinestore.api.auth.web.RegisterDto;
import com.devkh.onlinestore.api.auth.web.VerifiedDto;

public interface AuthService {
    void register(RegisterDto registerDto);

    void login(LoginDto loginDto);

    void verify(VerifiedDto verifiedDto);
}

package com.devkh.onlinestore.api.auth.web;

import com.devkh.onlinestore.api.auth.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;
    @PostMapping("/register")
    public Map<String ,String> register(@RequestBody @Valid RegisterDto registerDto){
        authService.register(registerDto);
        return Map.of("message","Please check your email and verify..!");
    }

    @PostMapping("/verify")
    public Map<String ,String> verify(@RequestBody VerifiedDto verifiedDto){
        authService.verify(verifiedDto);
        return Map.of("message","Congratulation! Email has been verified..!");

    }
}

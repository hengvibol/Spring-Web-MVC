package com.devkh.onlinestore.api.user.web;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record NewUserDto(
        @NotBlank
        String username,
        @NotBlank
        String email,
        @NotBlank
        String password,
        @NotBlank
        String nickName,
        Set<Integer>roleIds
) {
}

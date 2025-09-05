package com.devkh.onlinestore.api.auth.web;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record RegisterDto(@NotBlank
                          String username,
                          @NotBlank
                          String email,
                          @NotBlank
                          String password,
                          @NotBlank
                          String nickName,
                          Set<Integer> roleIds) {
}

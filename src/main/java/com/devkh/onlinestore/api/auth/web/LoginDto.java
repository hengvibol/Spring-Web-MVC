package com.devkh.onlinestore.api.auth.web;

import jakarta.validation.constraints.NotBlank;

public record LoginDto(@NotBlank
                       String email,
                       @NotBlank
                       String password) {
}

package com.devkh.onlinestore.api.auth.web;

import jakarta.validation.constraints.NotBlank;

public record VerifiedDto(@NotBlank String email, @NotBlank String verifiedCode) {
}

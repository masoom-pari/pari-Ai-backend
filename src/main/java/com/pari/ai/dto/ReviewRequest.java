package com.pari.ai.dto;

import jakarta.validation.constraints.NotBlank;

public record ReviewRequest(
        @NotBlank(message = "text cannot be Empty")
        String input,
        String language
) {
}
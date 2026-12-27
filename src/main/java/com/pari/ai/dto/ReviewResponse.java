package com.pari.ai.dto;

import java.util.List;

public record ReviewResponse(
        String summary,
        List<String> issues,
        String improvedCode,
        String source
) {
}

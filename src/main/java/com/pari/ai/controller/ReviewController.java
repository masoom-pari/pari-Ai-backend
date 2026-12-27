package com.pari.ai.controller;

import com.pari.ai.dto.ReviewRequest;
import com.pari.ai.dto.ReviewResponse;
import com.pari.ai.service.AiReviewService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/review")
@CrossOrigin(origins = "*")
public class ReviewController {
    private AiReviewService aiReviewService;

    public ReviewController(AiReviewService aiReviewService) {
        this.aiReviewService = aiReviewService;
    }

    @PostMapping
    public ReviewResponse analyze(@Valid @RequestBody ReviewRequest request) {
        return aiReviewService.review(request);
    }

    @GetMapping("/health")
    public String health() {
        return "ok";
    }
}

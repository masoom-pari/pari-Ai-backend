package com.pari.ai.service;

import com.pari.ai.dto.ReviewRequest;
import com.pari.ai.dto.ReviewResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;
@Service
public class AiReviewService {

    @Value("${gemini.api.key:}")
    private String apiKey;

    private final RestClient restClient = RestClient.create();

    public ReviewResponse review(ReviewRequest req){
    String lang = (req.language() == null || req.language().isBlank()) ?"java"
            : req.language();
     if(apiKey == null || apiKey.isBlank()){
         return new ReviewResponse(
                 " quick static check completed"
                         + lang +"snippet(DemoFallback mode).",
                 List.of(
                         "verify null checks and exception handling ." ,
                         "Ensure class / method name follow clean conversations.",
                         "Add GEMINI_API_KEY in for live AI analysis."
                 ),
                 req.input(),
                 "fallback"
         );
     }
     String prompt = "Review this " + lang + "code briefly. Give: 1) Summary , 2) key issues , 3) Improved idea.\n\n" + req.input();

        Map<String , Object> body = Map.of(
                "contents" , List.of(
                        Map.of("parts" , List.of(Map.of("text" , prompt)))
                )
        );
        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> res = restClient.post()
                    .uri("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=" + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(Map.class);

            String aiText = extractText(res);
            return new ReviewResponse(
                    aiText,
                    List.of("Generated via Gemini AI"),
                    req.input(),
                    "gemini-ai"
            );

        }catch(Exception ex){
            return new ReviewResponse(
                    "AI API error:" + ex.getMessage(),
                    List.of("Check API Key or rate limit."),
                    req.input(),
                    "error-fallvack"
            );


        }
    }

    @SuppressWarnings("unchecked")
    private String extractText(Map<String, Object> res) {
        if (res == null) {
            return "Empty response from AI.";
        }

        Object candidatesObj = res.get("candidates");
        if (!(candidatesObj instanceof List<?> candidates) || candidates.isEmpty()) {
            return "No analysis returned.";
        }

        Object firstCandidate = candidates.get(0);
        if (!(firstCandidate instanceof Map<?, ?> candidateMap)) {
            return "Invalid candidate format.";
        }

        Object contentObj = candidateMap.get("content");
        if (!(contentObj instanceof Map<?, ?> contentMap)) {
            return "Missing content in AI response.";
        }

        Object partsObj = contentMap.get("parts");
        if (!(partsObj instanceof List<?> parts) || parts.isEmpty()) {
            return "Missing parts in AI response.";
        }

        Object firstPart = parts.get(0);
        if (!(firstPart instanceof Map<?, ?> partMap)) {
            return "Invalid part format.";
        }

        Object textObj = partMap.get("text");
        return textObj != null ? textObj.toString() : "Empty text from AI.";
    }
}

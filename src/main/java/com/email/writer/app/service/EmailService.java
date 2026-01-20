package com.email.writer.app.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class EmailService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://generativelanguage.googleapis.com")
            .build();

    public String generateReply(String emailContent, String tone) {
        String prompt = """
                Write a %s email reply for the following email:

                "%s"
                """.formatted(tone, emailContent);

        return callGeminiAPI(prompt);
    }

    private String callGeminiAPI(String prompt) {
        try {
            Map<String, Object> body = Map.of(
                    "contents", new Object[]{
                            Map.of(
                                    "parts", new Object[]{
                                            Map.of("text", prompt)
                                    }
                            )
                    }
            );

            return webClient.post()
                    .uri(uriBuilder -> uriBuilder
                            
                            .path("/v1beta/models/gemini-1.5-flash:generateContent")

                            .queryParam("key", apiKey)
                            .build())
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .map(response -> {
                        var candidates = (java.util.List<Map<String, Object>>) response.get("candidates");
                        var content = (Map<String, Object>) candidates.get(0).get("content");
                        var parts = (java.util.List<Map<String, Object>>) content.get("parts");
                        return parts.get(0).get("text").toString();
                    })
                    .block();

        } catch (Exception e) {
            // ✅ Fallback so app NEVER crashes
            return """
                    Hi,

                    Thank you for your email. We have received your message and will respond shortly.

                    Best regards
                    """;
        }
    }
}




package com.ai.gemini_chat;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiService {

    @Value("${openrouter.api.key}")
    private String apiKey;

    private final WebClient webClient;

    public AiService(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("https://openrouter.ai/api/v1").build();
    }

    public String getResponse(String message) {

        Map<String, Object> body = new HashMap<>();
        body.put("model", "openai/gpt-3.5-turbo");

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "user", "content", message));

        body.put("messages", messages);

        Map response = webClient.post()
                .uri("/chat/completions")
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .header("HTTP-Referer", "http://localhost:3000")
                .header("X-Title", "AI Chat App")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        // 🔥 Extract actual AI message
        List choices = (List) response.get("choices");
        Map firstChoice = (Map) choices.get(0);
        Map messageMap = (Map) firstChoice.get("message");

        return (String) messageMap.get("content");
    }
}
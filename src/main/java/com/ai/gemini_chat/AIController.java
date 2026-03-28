package com.ai.gemini_chat;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/chat")
public class AIController {

    private final AiService aiService;

    public AIController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping
    public String chat(@RequestBody Map<String, String> request) {

        String message = request.get("message");

        if (message == null || message.isEmpty()) {
            return "Message is empty!";
        }
        return aiService.getResponse(request.get("message"));
    }
}
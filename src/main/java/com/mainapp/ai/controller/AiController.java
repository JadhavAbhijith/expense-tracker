package com.mainapp.ai.controller;

import com.mainapp.ai.dto.AiRequestDTO;
import com.mainapp.ai.dto.AiResponseDTO;
import com.mainapp.ai.service.AiService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin("*")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    // 🤖 AI interaction endpoint
    @PostMapping("/ask")
    public AiResponseDTO askAi(
            @RequestParam Long userId,
            @RequestBody AiRequestDTO request
    ) {
        return aiService.processQuery(userId, request.getQuestion());
    }
}

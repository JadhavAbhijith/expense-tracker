package com.mainapp.ai.service;

import com.mainapp.ai.dto.AiResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class AiResponseFormatter {

    public AiResponseDTO format(String rawText) {

        AiResponseDTO dto = new AiResponseDTO();
        dto.setMessage(rawText);
        dto.setSource("AI Assistant");
        return dto;
    }
}

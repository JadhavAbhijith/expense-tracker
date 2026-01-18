package com.mainapp.reports.service;

import com.mainapp.reports.dto.AiSummaryDTO;
import org.springframework.stereotype.Service;

@Service
public class AiSummaryService {

    // 🔌 Placeholder — plug Gemini / OpenAI later
    public AiSummaryDTO generateSummary(Long userId) {

        AiSummaryDTO dto = new AiSummaryDTO();
        dto.setSummary(
            "Your spending increased on food and transport this month. " +
            "Consider reducing discretionary expenses to improve savings."
        );

        return dto;
    }
}

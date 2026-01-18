package com.mainapp.ai.provider;

import org.springframework.stereotype.Component;

@Component
public class AiProvider {

    // 🔁 Replace later with OpenAI / Gemini
    public String generateResponse(String question, String context) {

        return """
               🤖 AI Insight

               Based on your data:
               %s

               Question:
               %s

               Suggestion:
               You may want to reduce discretionary spending and
               allocate a fixed monthly budget.
               """.formatted(context, question);
    }
}

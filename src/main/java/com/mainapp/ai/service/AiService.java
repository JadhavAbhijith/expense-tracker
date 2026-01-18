package com.mainapp.ai.service;

import com.mainapp.ai.dto.AiResponseDTO;
import com.mainapp.ai.provider.AiProvider;
import com.mainapp.transaction.entity.Transaction;
import com.mainapp.history.repository.HistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AiService {

    private final HistoryRepository historyRepository;
    private final AiContextBuilder contextBuilder;
    private final AiProvider aiProvider;
    private final AiResponseFormatter formatter;

    public AiService(
            HistoryRepository historyRepository,
            AiContextBuilder contextBuilder,
            AiProvider aiProvider,
            AiResponseFormatter formatter
    ) {
        this.historyRepository = historyRepository;
        this.contextBuilder = contextBuilder;
        this.aiProvider = aiProvider;
        this.formatter = formatter;
    }

    public AiResponseDTO processQuery(Long userId, String question) {

        List<Transaction> transactions =
                historyRepository.findAllForExport(userId);

        String context =
                contextBuilder.buildContext(transactions);

        String aiRawResponse =
                aiProvider.generateResponse(question, context);

        return formatter.format(aiRawResponse);
    }
}

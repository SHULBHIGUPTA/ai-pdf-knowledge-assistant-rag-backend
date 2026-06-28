package com.example.pka.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class VectorStoreService {

    private final EmbeddingService embeddingService;

    private final List<String> documentChunks = new ArrayList<>();

    public VectorStoreService(EmbeddingService embeddingService) {
        this.embeddingService = embeddingService;
    }

    public int saveDocument(String text) {

        documentChunks.clear();

        List<String> chunks = splitIntoChunks(text, 800);

        documentChunks.addAll(chunks);

        return documentChunks.size();
    }

    public List<String> searchRelevantChunks(String question) {

        if (documentChunks.isEmpty()) {
            return List.of("No PDF uploaded yet.");
        }

        List<String> questionTokens = embeddingService.tokenize(question);

        return documentChunks.stream()
                .sorted(
                        Comparator.comparingInt(
                                chunk -> -calculateScore(chunk, questionTokens)
                        )
                )
                .limit(3)
                .toList();
    }

    private int calculateScore(String chunk, List<String> questionTokens) {

        List<String> chunkTokens = embeddingService.tokenize(chunk);

        int score = 0;

        for (String token : questionTokens) {
            if (chunkTokens.contains(token)) {
                score++;
            }
        }

        return score;
    }

    private List<String> splitIntoChunks(String text, int chunkSize) {

        List<String> chunks = new ArrayList<>();

        int start = 0;

        while (start < text.length()) {

            int end = Math.min(start + chunkSize, text.length());

            String chunk = text.substring(start, end).trim();

            if (!chunk.isBlank()) {
                chunks.add(chunk);
            }

            start = end;
        }

        return chunks;
    }
}
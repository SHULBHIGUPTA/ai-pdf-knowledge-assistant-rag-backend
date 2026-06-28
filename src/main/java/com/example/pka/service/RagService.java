package com.example.pka.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RagService {

    private final VectorStoreService vectorStoreService;

    public RagService(VectorStoreService vectorStoreService) {
        this.vectorStoreService = vectorStoreService;
    }

    public String generateAnswer(String question) {

        List<String> relevantChunks =
                vectorStoreService.searchRelevantChunks(question);

        String context =
                String.join("\n\n", relevantChunks);

        return """
                Based on the uploaded PDF:

                %s

                Question:
                %s
                """
                .formatted(context, question);
    }

    public List<String> getSources(String question) {
        return vectorStoreService.searchRelevantChunks(question);
    }
}
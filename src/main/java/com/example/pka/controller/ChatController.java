package com.example.pka.controller;

import com.example.pka.dto.AskRequest;
import com.example.pka.dto.AskResponse;
import com.example.pka.service.RagService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final RagService ragService;

    public ChatController(RagService ragService) {
        this.ragService = ragService;
    }

    @PostMapping("/ask")
    public ResponseEntity<?> askQuestion(
            @RequestBody AskRequest request
    ) {

        try {

            String question = request.getQuestion();

            if (question == null || question.isBlank()) {
                return ResponseEntity.badRequest()
                        .body("Question is required");
            }

            String answer =
                    ragService.generateAnswer(question);

            List<String> sources =
                    ragService.getSources(question);

            AskResponse response =
                    new AskResponse(answer, sources);

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError()
                    .body("Question answering failed: " + e.getMessage());
        }
    }
}
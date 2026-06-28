package com.example.pka.controller;

import com.example.pka.dto.UploadResponse;
import com.example.pka.service.PdfService;
import com.example.pka.service.VectorStoreService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/pdf")
public class PdfController {

    private final PdfService pdfService;
    private final VectorStoreService vectorStoreService;

    public PdfController(
            PdfService pdfService,
            VectorStoreService vectorStoreService
    ) {
        this.pdfService = pdfService;
        this.vectorStoreService = vectorStoreService;
    }

    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> uploadPdf(
            @RequestParam("file") MultipartFile file
    ) {

        try {

            String extractedText = pdfService.extractText(file);

            int totalChunks =
                    vectorStoreService.saveDocument(extractedText);

            UploadResponse response =
                    new UploadResponse(
                            "PDF uploaded and indexed successfully",
                            file.getOriginalFilename(),
                            totalChunks
                    );

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError()
                    .body("PDF upload failed: " + e.getMessage());
        }
    }
}
package com.example.pka.service;

import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PdfService {

    private final Tika tika = new Tika();

    public String extractText(MultipartFile file) {

        try {

            String fileName = file.getOriginalFilename();

            if (fileName == null || fileName.isBlank()) {
                throw new RuntimeException("Invalid file name");
            }

            if (!fileName.toLowerCase().endsWith(".pdf")) {
                throw new RuntimeException("Only PDF files are supported");
            }

            String text = tika.parseToString(file.getInputStream());

            if (text == null || text.isBlank()) {
                throw new RuntimeException("Could not extract text from PDF");
            }

            return text.trim();

        } catch (Exception e) {
            throw new RuntimeException("PDF text extraction failed: " + e.getMessage(), e);
        }
    }
}
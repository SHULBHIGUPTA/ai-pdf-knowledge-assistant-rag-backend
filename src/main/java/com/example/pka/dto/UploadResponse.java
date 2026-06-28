package com.example.pka.dto;

public class UploadResponse {

    private String message;
    private String fileName;
    private int totalChunks;

    public UploadResponse() {
    }

    public UploadResponse(String message, String fileName, int totalChunks) {
        this.message = message;
        this.fileName = fileName;
        this.totalChunks = totalChunks;
    }

    public String getMessage() {
        return message;
    }

    public String getFileName() {
        return fileName;
    }

    public int getTotalChunks() {
        return totalChunks;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setTotalChunks(int totalChunks) {
        this.totalChunks = totalChunks;
    }
}

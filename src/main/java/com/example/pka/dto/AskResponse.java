package com.example.pka.dto;

import java.util.List;

public class AskResponse {

    private String answer;
    private List<String> sources;

    public AskResponse() {
    }

    public AskResponse(String answer, List<String> sources) {
        this.answer = answer;
        this.sources = sources;
    }

    public String getAnswer() {
        return answer;
    }

    public List<String> getSources() {
        return sources;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public void setSources(List<String> sources) {
        this.sources = sources;
    }
}
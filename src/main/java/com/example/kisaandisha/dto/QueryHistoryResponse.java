package com.example.kisaandisha.dto;

public class QueryHistoryResponse {

    private Long id;
    private String cropName;
    private String question;
    private String aiResponse;
    private String createdAt;

    public QueryHistoryResponse() {
    }

    public QueryHistoryResponse(
            Long id,
            String cropName,
            String question,
            String aiResponse,
            String createdAt) {

        this.id = id;
        this.cropName = cropName;
        this.question = question;
        this.aiResponse = aiResponse;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getCropName() {
        return cropName;
    }

    public String getQuestion() {
        return question;
    }

    public String getAiResponse() {
        return aiResponse;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
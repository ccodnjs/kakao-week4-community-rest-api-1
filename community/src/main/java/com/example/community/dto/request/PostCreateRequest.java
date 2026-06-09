package com.example.community.dto.request;

public class PostCreateRequest {

    private Long userId;
    private String title;
    private String content;

    public Long getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
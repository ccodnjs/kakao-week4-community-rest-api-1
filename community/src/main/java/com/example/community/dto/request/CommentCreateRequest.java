package com.example.community.dto.request;

public class CommentCreateRequest {

    private Long userId;
    private String content;

    public Long getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }
}

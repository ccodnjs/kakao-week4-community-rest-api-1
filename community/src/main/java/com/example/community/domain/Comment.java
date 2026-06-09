package com.example.community.domain;

public class Comment {

    private Long id;
    private Long postId;
    private Long userId;
    private String content;

    public Comment(Long id, Long postId, Long userId, String content) {
        this.id = id;
        this.postId = postId;
        this.userId = userId;
        this.content = content;
    }

    public void update(String content) {
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public Long getPostId() {
        return postId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }
}
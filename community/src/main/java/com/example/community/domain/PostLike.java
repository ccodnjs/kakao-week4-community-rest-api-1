package com.example.community.domain;

public class PostLike {

    private Long id;
    private Long postId;
    private Long userId;

    public PostLike(Long id, Long postId, Long userId) {
        this.id = id;
        this.postId = postId;
        this.userId = userId;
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
}

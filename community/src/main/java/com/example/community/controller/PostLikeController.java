package com.example.community.controller;

import com.example.community.domain.PostLike;
import com.example.community.dto.request.PostLikeRequest;
import com.example.community.service.PostLikeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts/{postId}/likes")
public class PostLikeController {

    private final PostLikeService postLikeService;

    public PostLikeController(PostLikeService postLikeService) {
        this.postLikeService = postLikeService;
    }

    @PostMapping
    public ResponseEntity<PostLike> likePost(
            @PathVariable Long postId,
            @RequestBody PostLikeRequest request
    ) {
        PostLike postLike = postLikeService.likePost(
                postId,
                request.getUserId()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(postLike);
    }

    @DeleteMapping
    public ResponseEntity<String> unlikePost(
            @PathVariable Long postId,
            @RequestBody PostLikeRequest request
    ) {
        String message = postLikeService.unlikePost(
                postId,
                request.getUserId()
        );

        return ResponseEntity.ok(message);
    }
}
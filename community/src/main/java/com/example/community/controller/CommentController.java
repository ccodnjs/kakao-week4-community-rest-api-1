package com.example.community.controller;

import com.example.community.domain.Comment;
import com.example.community.dto.request.CommentCreateRequest;
import com.example.community.dto.request.CommentUpdateRequest;
import com.example.community.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<Comment> createComment(
            @PathVariable Long postId,
            @RequestBody CommentCreateRequest request
    ) {
        Comment comment = commentService.createComment(
                postId,
                request.getUserId(),
                request.getContent()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(comment);
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long postId) {
        List<Comment> comments = commentService.getComments(postId);

        return ResponseEntity.ok(comments);
    }

    @PatchMapping("/comments/{commentId}")
    public ResponseEntity<Comment> updateComment(
            @PathVariable Long commentId,
            @RequestBody CommentUpdateRequest request
    ) {
        Comment comment = commentService.updateComment(
                commentId,
                request.getContent()
        );

        return ResponseEntity.ok(comment);
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentId) {
        String message = commentService.deleteComment(commentId);

        return ResponseEntity.ok(message);
    }
}

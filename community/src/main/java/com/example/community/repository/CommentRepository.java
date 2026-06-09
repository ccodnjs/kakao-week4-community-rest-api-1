package com.example.community.repository;

import com.example.community.domain.Comment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CommentRepository {

    private final Map<Long, Comment> store = new HashMap<>();
    private long sequence = 1L;

    public Comment save(Comment comment) {
        store.put(comment.getId(), comment);
        return comment;
    }

    public Long nextId() {
        return sequence++;
    }

    public List<Comment> findByPostId(Long postId) {
        List<Comment> comments = new ArrayList<>();

        for (Comment comment : store.values()) {
            if (comment.getPostId().equals(postId)) {
                comments.add(comment);
            }
        }

        return comments;
    }

    public Comment findById(Long id) {
        return store.get(id);
    }

    public void delete(Long id) {
        store.remove(id);
    }
}

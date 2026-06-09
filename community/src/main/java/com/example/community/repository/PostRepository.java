package com.example.community.repository;

import com.example.community.domain.Post;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class PostRepository {

    private final Map<Long, Post> store = new HashMap<>();
    private long sequence = 1L;

    public Post save(Post post) {
        store.put(post.getId(), post);
        return post;
    }

    public Long nextId() {
        return sequence++;
    }

    public List<Post> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Post> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public void delete(Long id) {
        store.remove(id);
    }
}
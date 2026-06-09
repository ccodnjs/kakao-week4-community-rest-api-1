package com.example.community.repository;

import com.example.community.domain.PostLike;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class PostLikeRepository {

    private final Map<Long, PostLike> store = new HashMap<>();
    private long sequence = 1L;

    public PostLike save(PostLike postLike) {
        store.put(postLike.getId(), postLike);
        return postLike;
    }

    public Long nextId() {
        return sequence++;
    }

    public Optional<PostLike> findByPostIdAndUserId(Long postId, Long userId) {
        return store.values().stream()
                .filter(postLike ->
                        postLike.getPostId().equals(postId)
                                && postLike.getUserId().equals(userId)
                )
                .findFirst();
    }

    public void delete(Long id) {
        store.remove(id);
    }
}

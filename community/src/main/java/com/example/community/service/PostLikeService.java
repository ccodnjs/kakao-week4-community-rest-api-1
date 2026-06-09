// 게시글 존재 확인
//사용자 존재 확인
//이미 좋아요 눌렀는지 확인
//좋아요 저장 또는 삭제
package com.example.community.service;

import com.example.community.domain.PostLike;
import com.example.community.repository.PostLikeRepository;
import com.example.community.repository.PostRepository;
import com.example.community.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class PostLikeService {

    private final PostLikeRepository postLikeRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostLikeService(
            PostLikeRepository postLikeRepository,
            PostRepository postRepository,
            UserRepository userRepository
    ) {
        this.postLikeRepository = postLikeRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public PostLike likePost(Long postId, Long userId) {
        postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게시글입니다."));

        userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다."));

        postLikeRepository.findByPostIdAndUserId(postId, userId)
                .ifPresent(postLike -> {
                    throw new IllegalArgumentException("이미 좋아요를 누른 게시글입니다.");
                });

        Long postLikeId = postLikeRepository.nextId();

        PostLike postLike = new PostLike(postLikeId, postId, userId);

        return postLikeRepository.save(postLike);
    }

    public String unlikePost(Long postId, Long userId) {
        postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게시글입니다."));

        userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다."));

        PostLike postLike = postLikeRepository.findByPostIdAndUserId(postId, userId)
                .orElseThrow(() -> new IllegalArgumentException("좋아요를 누른 기록이 없습니다."));

        postLikeRepository.delete(postLike.getId());

        return "게시글 좋아요 취소에 성공했습니다.";
    }
}

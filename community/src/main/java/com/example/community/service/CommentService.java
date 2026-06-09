// 존재하는 게시글인가?
// 존재하는 사용자인가?
package com.example.community.service;

import com.example.community.domain.Comment;
import com.example.community.repository.CommentRepository;
import com.example.community.repository.PostRepository;
import com.example.community.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentService(
            CommentRepository commentRepository,
            PostRepository postRepository,
            UserRepository userRepository
    ) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    public Comment createComment(Long postId, Long userId, String content) {
        postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게시글입니다."));

        userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 사용자입니다."));

        Long commentId = commentRepository.nextId();

        Comment comment = new Comment(commentId, postId, userId, content);

        return commentRepository.save(comment);
    }

    public List<Comment> getComments(Long postId) {
        postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 게시글입니다."));

        return commentRepository.findByPostId(postId);
    }

    public Comment updateComment(Long commentId, String content) {
        Comment comment = commentRepository.findById(commentId);

        if (comment == null) {
            throw new IllegalArgumentException("존재하지 않는 댓글입니다.");
        }

        comment.update(content);

        return comment;
    }

    public String deleteComment(Long commentId) {
        Comment comment = commentRepository.findById(commentId);

        if (comment == null) {
            throw new IllegalArgumentException("존재하지 않는 댓글입니다.");
        }

        commentRepository.delete(commentId);

        return "댓글 삭제에 성공했습니다.";
    }
}

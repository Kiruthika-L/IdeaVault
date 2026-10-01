package com.ideavault.ideavault.service;

import com.ideavault.ideavault.model.Comment;
import com.ideavault.ideavault.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public Comment addComment(Comment comment) {
        return commentRepository.save(comment);
    }

    public List<Comment> getCommentsForIdea(Long ideaId) {
        return commentRepository.findByIdeaId(ideaId);
    }
}
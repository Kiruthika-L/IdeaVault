package com.ideavault.ideavault.controller;

import com.ideavault.ideavault.model.Comment;
import com.ideavault.ideavault.service.CommentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public Comment addComment(@RequestBody Comment comment) {
        return commentService.addComment(comment);
    }

    @GetMapping("/idea/{ideaId}")
    public List<Comment> getCommentsForIdea(
            @PathVariable Long ideaId) {

        return commentService.getCommentsForIdea(ideaId);
    }
}
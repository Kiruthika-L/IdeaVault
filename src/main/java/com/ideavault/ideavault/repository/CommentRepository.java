package com.ideavault.ideavault.repository;

import com.ideavault.ideavault.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByIdeaId(Long ideaId);
}
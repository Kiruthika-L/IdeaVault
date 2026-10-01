package com.ideavault.ideavault.repository;

import com.ideavault.ideavault.model.ProjectInteraction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectInteractionRepository
        extends JpaRepository<ProjectInteraction, Long> {

    Optional<ProjectInteraction> findByIdeaIdAndUserId(
            Long ideaId,
            Long userId
    );

    List<ProjectInteraction> findByUserIdAndSavedTrue(
            Long userId
    );
}
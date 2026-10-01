package com.ideavault.ideavault.service;

import com.ideavault.ideavault.model.ProjectInteraction;
import com.ideavault.ideavault.repository.ProjectInteractionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectInteractionService {

    private final ProjectInteractionRepository interactionRepository;

    public ProjectInteractionService(
            ProjectInteractionRepository interactionRepository) {

        this.interactionRepository = interactionRepository;
    }

    public ProjectInteraction toggleLike(
            Long ideaId,
            Long userId) {

        ProjectInteraction interaction =
                interactionRepository
                        .findByIdeaIdAndUserId(ideaId, userId)
                        .orElseGet(ProjectInteraction::new);

        interaction.setIdeaId(ideaId);
        interaction.setUserId(userId);

        interaction.setLiked(!interaction.isLiked());

        return interactionRepository.save(interaction);
    }

    public ProjectInteraction toggleSave(
            Long ideaId,
            Long userId) {

        ProjectInteraction interaction =
                interactionRepository
                        .findByIdeaIdAndUserId(ideaId, userId)
                        .orElseGet(ProjectInteraction::new);

        interaction.setIdeaId(ideaId);
        interaction.setUserId(userId);

        interaction.setSaved(!interaction.isSaved());

        return interactionRepository.save(interaction);
    }

    public ProjectInteraction getInteraction(
            Long ideaId,
            Long userId) {

        return interactionRepository
                .findByIdeaIdAndUserId(ideaId, userId)
                .orElse(null);
    }
    public List<ProjectInteraction> getSavedProjects(Long userId) {

        return interactionRepository
                .findByUserIdAndSavedTrue(userId);
    }
}
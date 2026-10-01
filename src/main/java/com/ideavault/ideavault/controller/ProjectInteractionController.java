package com.ideavault.ideavault.controller;

import com.ideavault.ideavault.model.ProjectInteraction;
import com.ideavault.ideavault.service.ProjectInteractionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interactions")
public class ProjectInteractionController {

    private final ProjectInteractionService interactionService;

    public ProjectInteractionController(
            ProjectInteractionService interactionService) {

        this.interactionService = interactionService;
    }

    @PutMapping("/like")
    public ProjectInteraction toggleLike(
            @RequestParam Long ideaId,
            @RequestParam Long userId) {

        return interactionService.toggleLike(
                ideaId,
                userId
        );
    }

    @PutMapping("/save")
    public ProjectInteraction toggleSave(
            @RequestParam Long ideaId,
            @RequestParam Long userId) {

        return interactionService.toggleSave(
                ideaId,
                userId
        );
    }

    @GetMapping
    public ProjectInteraction getInteraction(
            @RequestParam Long ideaId,
            @RequestParam Long userId) {

        return interactionService.getInteraction(
                ideaId,
                userId
        );
    }
    @GetMapping("/saved/{userId}")
    public java.util.List<ProjectInteraction> getSavedProjects(
            @PathVariable Long userId) {

        return interactionService.getSavedProjects(userId);
    }
}
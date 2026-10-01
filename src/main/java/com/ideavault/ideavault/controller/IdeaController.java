package com.ideavault.ideavault.controller;

import com.ideavault.ideavault.model.ProjectIdea;
import com.ideavault.ideavault.service.IdeaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ideas")
public class IdeaController {

    private final IdeaService ideaService;

    public IdeaController(IdeaService ideaService) {
        this.ideaService = ideaService;
    }

    // Test endpoint
    @GetMapping("/hello")
    public String hello() {
        return "Welcome to IdeaVault!";
    }

    // Get all project ideas
    @GetMapping
    public List<ProjectIdea> getAllIdeas() {
        return ideaService.getAllIdeas();
    }

    // Create a new project idea
    @PostMapping
    public ProjectIdea createIdea(@RequestBody ProjectIdea idea) {
        return ideaService.createIdea(idea);
    }

    // Search project ideas by title
    @GetMapping("/search")
    public List<ProjectIdea> searchByTitle(@RequestParam String title) {
        return ideaService.searchByTitle(title);
    }

    // Filter project ideas by domain
    @GetMapping("/domain/{domain}")
    public List<ProjectIdea> filterByDomain(@PathVariable String domain) {
        return ideaService.filterByDomain(domain);
    }

    // Search project ideas by required skill
    @GetMapping("/skill/{skill}")
    public List<ProjectIdea> searchBySkill(@PathVariable String skill) {
        return ideaService.searchBySkill(skill);
    }
    @GetMapping("/user/{userId}")
    public List<ProjectIdea> getIdeasByUser(@PathVariable Long userId) {
        return ideaService.getIdeasByUser(userId);
    }
    // Get a single project idea by ID
    @GetMapping("/{id}")
    public ResponseEntity<ProjectIdea> getIdeaById(@PathVariable Long id) {
        return ideaService.getIdeaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PutMapping("/{id}/status")
    public ProjectIdea updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return ideaService.updateStatus(id, status);
    }
}
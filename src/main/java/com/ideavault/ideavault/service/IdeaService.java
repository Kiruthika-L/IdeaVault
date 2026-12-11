package com.ideavault.ideavault.service;

import com.ideavault.ideavault.exception.ResourceNotFoundException;
import com.ideavault.ideavault.model.ProjectIdea;
import com.ideavault.ideavault.repository.ProjectIdeaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IdeaService {

    private final ProjectIdeaRepository projectIdeaRepository;

    public IdeaService(ProjectIdeaRepository projectIdeaRepository) {
        this.projectIdeaRepository = projectIdeaRepository;
    }

    public List<ProjectIdea> getAllIdeas() {
        return projectIdeaRepository.findAll();
    }

    public ProjectIdea createIdea(ProjectIdea idea) {
        return projectIdeaRepository.save(idea);
    }

    public Optional<ProjectIdea> getIdeaById(Long id) {
        return projectIdeaRepository.findById(id);
    }

    public List<ProjectIdea> searchByTitle(String title) {
        return projectIdeaRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<ProjectIdea> filterByDomain(String domain) {
        return projectIdeaRepository.findByDomainIgnoreCase(domain);
    }

    public List<ProjectIdea> searchBySkill(String skill) {
        return projectIdeaRepository.findByRequiredSkillsContainingIgnoreCase(skill);
    }

    // Get project ideas created by a particular user
    public List<ProjectIdea> getIdeasByUser(Long userId) {
        return projectIdeaRepository.findByCreatedBy(userId);
    }
    public ProjectIdea updateStatus(
            Long ideaId,
            String status) {

        ProjectIdea idea =
                projectIdeaRepository
                        .findById(ideaId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Project idea not found"
                                ));

        idea.setStatus(status);

        return projectIdeaRepository.save(idea);
    }
}
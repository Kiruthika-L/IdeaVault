package com.ideavault.ideavault.repository;

import com.ideavault.ideavault.model.ProjectIdea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectIdeaRepository extends JpaRepository<ProjectIdea, Long> {

    List<ProjectIdea> findByTitleContainingIgnoreCase(String title);

    List<ProjectIdea> findByDomainIgnoreCase(String domain);

    List<ProjectIdea> findByRequiredSkillsContainingIgnoreCase(String skill);

    // Find project ideas created by a particular user
    List<ProjectIdea> findByCreatedBy(Long createdBy);
}
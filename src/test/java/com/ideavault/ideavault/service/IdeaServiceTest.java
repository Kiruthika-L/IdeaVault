package com.ideavault.ideavault.service;

import com.ideavault.ideavault.model.ProjectIdea;
import com.ideavault.ideavault.repository.ProjectIdeaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class IdeaServiceTest {

    private ProjectIdeaRepository repository;
    private IdeaService service;

    @BeforeEach
    void setUp() {
        repository = mock(ProjectIdeaRepository.class);
        service = new IdeaService(repository);
    }

    private static ProjectIdea idea(Long id, String status) {
        return new ProjectIdea(id, "Smart Campus Navigation", "Indoor maps",
                "IoT", "Java, Android", status, 7L);
    }

    @Test
    void updateStatusPersistsNewStatus() {
        ProjectIdea existing = idea(1L, "OPEN");
        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(ProjectIdea.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProjectIdea updated = service.updateStatus(1L, "IN_PROGRESS");

        assertThat(updated.getStatus()).isEqualTo("IN_PROGRESS");
        verify(repository).save(existing);
    }

    @Test
    void updateStatusFailsForUnknownIdea() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.updateStatus(99L, "COMPLETED"))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Project idea not found");
        verify(repository, never()).save(any());
    }

    @Test
    void queriesDelegateToRepository() {
        List<ProjectIdea> ideas = List.of(idea(1L, "OPEN"));
        when(repository.findByTitleContainingIgnoreCase("campus")).thenReturn(ideas);
        when(repository.findByDomainIgnoreCase("iot")).thenReturn(ideas);
        when(repository.findByRequiredSkillsContainingIgnoreCase("java")).thenReturn(ideas);
        when(repository.findByCreatedBy(7L)).thenReturn(ideas);

        assertThat(service.searchByTitle("campus")).isEqualTo(ideas);
        assertThat(service.filterByDomain("iot")).isEqualTo(ideas);
        assertThat(service.searchBySkill("java")).isEqualTo(ideas);
        assertThat(service.getIdeasByUser(7L)).isEqualTo(ideas);
    }
}

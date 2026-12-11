package com.ideavault.ideavault.service;

import com.ideavault.ideavault.model.ProjectInteraction;
import com.ideavault.ideavault.repository.ProjectInteractionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ProjectInteractionServiceTest {

    private ProjectInteractionRepository repository;
    private ProjectInteractionService service;

    @BeforeEach
    void setUp() {
        repository = mock(ProjectInteractionRepository.class);
        service = new ProjectInteractionService(repository);
        when(repository.save(any(ProjectInteraction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void firstLikeCreatesInteractionForIdeaAndUser() {
        when(repository.findByIdeaIdAndUserId(1L, 2L)).thenReturn(Optional.empty());

        ProjectInteraction result = service.toggleLike(1L, 2L);

        assertThat(result.getIdeaId()).isEqualTo(1L);
        assertThat(result.getUserId()).isEqualTo(2L);
        assertThat(result.isLiked()).isTrue();
        assertThat(result.isSaved()).isFalse();
    }

    @Test
    void likeTogglesOffWithoutTouchingSaved() {
        when(repository.findByIdeaIdAndUserId(1L, 2L)).thenReturn(Optional.of(
                new ProjectInteraction(10L, 1L, 2L, true, true)));

        ProjectInteraction result = service.toggleLike(1L, 2L);

        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.isLiked()).isFalse();
        assertThat(result.isSaved()).isTrue();
    }

    @Test
    void saveTogglesWithoutTouchingLiked() {
        when(repository.findByIdeaIdAndUserId(1L, 2L)).thenReturn(Optional.of(
                new ProjectInteraction(10L, 1L, 2L, true, false)));

        ProjectInteraction result = service.toggleSave(1L, 2L);

        assertThat(result.isSaved()).isTrue();
        assertThat(result.isLiked()).isTrue();
    }

    @Test
    void getInteractionReturnsNullWhenNoneExists() {
        when(repository.findByIdeaIdAndUserId(1L, 2L)).thenReturn(Optional.empty());

        assertThat(service.getInteraction(1L, 2L)).isNull();
    }
}

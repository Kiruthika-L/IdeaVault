package com.ideavault.ideavault.repository;

import com.ideavault.ideavault.model.JoinRequest;
import com.ideavault.ideavault.model.ProjectIdea;
import com.ideavault.ideavault.model.ProjectInteraction;
import com.ideavault.ideavault.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercises the derived query methods against a real (in-memory H2) database,
 * so a typo in a method name or a column mapping change fails the build.
 * Uses the H2 datasource from src/test/resources/application.properties
 * (rather than a generated one) so its MySQL-compatibility settings apply.
 */
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class RepositoryQueryTest {

    @Autowired
    private ProjectIdeaRepository ideaRepository;

    @Autowired
    private ProjectInteractionRepository interactionRepository;

    @Autowired
    private JoinRequestRepository joinRequestRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void projectIdeaSearchesAreCaseInsensitive() {
        ideaRepository.save(new ProjectIdea(null, "Smart Campus Navigation",
                "Indoor maps", "IoT", "Java, Android", "OPEN", 1L));
        ideaRepository.save(new ProjectIdea(null, "AI Waste Detection",
                "Classify waste", "AI", "Python, TensorFlow", "OPEN", 2L));

        assertThat(ideaRepository.findByTitleContainingIgnoreCase("campus"))
                .extracting(ProjectIdea::getTitle)
                .containsExactly("Smart Campus Navigation");
        assertThat(ideaRepository.findByDomainIgnoreCase("ai"))
                .extracting(ProjectIdea::getTitle)
                .containsExactly("AI Waste Detection");
        assertThat(ideaRepository.findByRequiredSkillsContainingIgnoreCase("tensorflow"))
                .hasSize(1);
        assertThat(ideaRepository.findByCreatedBy(1L))
                .extracting(ProjectIdea::getTitle)
                .containsExactly("Smart Campus Navigation");
    }

    @Test
    void savedProjectsOnlyIncludeSavedInteractionsForThatUser() {
        interactionRepository.save(new ProjectInteraction(null, 1L, 5L, false, true));
        interactionRepository.save(new ProjectInteraction(null, 2L, 5L, true, false));
        interactionRepository.save(new ProjectInteraction(null, 3L, 6L, false, true));

        assertThat(interactionRepository.findByUserIdAndSavedTrue(5L))
                .extracting(ProjectInteraction::getIdeaId)
                .containsExactly(1L);
        assertThat(interactionRepository.findByIdeaIdAndUserId(2L, 5L))
                .get()
                .extracting(ProjectInteraction::isLiked)
                .isEqualTo(true);
    }

    @Test
    void joinRequestsAreFoundByIdeaAndStudentEmail() {
        joinRequestRepository.save(new JoinRequest(null, 1L, "Ravi",
                "ravi@example.com", "hi", "PENDING"));
        joinRequestRepository.save(new JoinRequest(null, 2L, "Mei",
                "mei@example.com", "hi", "PENDING"));

        assertThat(joinRequestRepository.findByIdeaId(1L)).hasSize(1);
        assertThat(joinRequestRepository.findByStudentEmail("mei@example.com"))
                .extracting(JoinRequest::getIdeaId)
                .containsExactly(2L);
    }

    @Test
    void userLookupByEmail() {
        userRepository.save(new User(null, "Asha", "asha@example.com",
                "$2a$10$abcdefghijklmnopqrstuv0123456789ABCDEFGHIJKLMNOPQRSTU", "Java", "STUDENT"));

        assertThat(userRepository.existsByEmail("asha@example.com")).isTrue();
        assertThat(userRepository.existsByEmail("other@example.com")).isFalse();
        assertThat(userRepository.findByEmail("asha@example.com")).isPresent();
    }
}

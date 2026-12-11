package com.ideavault.ideavault.service;

import com.ideavault.ideavault.model.JoinRequest;
import com.ideavault.ideavault.repository.JoinRequestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class JoinRequestServiceTest {

    private JoinRequestRepository repository;
    private JoinRequestService service;

    @BeforeEach
    void setUp() {
        repository = mock(JoinRequestRepository.class);
        service = new JoinRequestService(repository);
        when(repository.save(any(JoinRequest.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void newRequestIsAlwaysPendingEvenIfClientSendsAnotherStatus() {
        JoinRequest request = new JoinRequest(null, 1L, "Ravi",
                "ravi@example.com", "I can help", "ACCEPTED");

        assertThat(service.createJoinRequest(request).getStatus())
                .isEqualTo("PENDING");
    }

    @Test
    void acceptAndRejectUpdateStatus() {
        when(repository.findById(5L)).thenReturn(Optional.of(
                new JoinRequest(5L, 1L, "Ravi", "ravi@example.com", "hi", "PENDING")));
        assertThat(service.acceptRequest(5L).getStatus()).isEqualTo("ACCEPTED");

        when(repository.findById(6L)).thenReturn(Optional.of(
                new JoinRequest(6L, 1L, "Mei", "mei@example.com", "hi", "PENDING")));
        assertThat(service.rejectRequest(6L).getStatus()).isEqualTo("REJECTED");
    }

    @Test
    void acceptAndRejectFailForUnknownRequest() {
        when(repository.findById(42L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.acceptRequest(42L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Join request not found");
        assertThatThrownBy(() -> service.rejectRequest(42L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Join request not found");
    }
}

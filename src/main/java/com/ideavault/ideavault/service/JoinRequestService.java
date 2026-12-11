package com.ideavault.ideavault.service;

import com.ideavault.ideavault.exception.ResourceNotFoundException;
import com.ideavault.ideavault.model.JoinRequest;
import com.ideavault.ideavault.repository.JoinRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JoinRequestService {

    private final JoinRequestRepository joinRequestRepository;

    public JoinRequestService(JoinRequestRepository joinRequestRepository) {
        this.joinRequestRepository = joinRequestRepository;
    }

    public JoinRequest createJoinRequest(JoinRequest request) {

        request.setStatus("PENDING");

        return joinRequestRepository.save(request);
    }

    public List<JoinRequest> getAllJoinRequests() {

        return joinRequestRepository.findAll();
    }

    public List<JoinRequest> getRequestsForIdea(Long ideaId) {

        return joinRequestRepository.findByIdeaId(ideaId);
    }
    public List<JoinRequest> getRequestsByStudentEmail(String studentEmail) {
        return joinRequestRepository.findByStudentEmail(studentEmail);
    }

    public JoinRequest acceptRequest(Long id) {

        JoinRequest request = joinRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Join request not found"));

        request.setStatus("ACCEPTED");

        return joinRequestRepository.save(request);
    }


    public JoinRequest rejectRequest(Long id) {

        JoinRequest request = joinRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Join request not found"));

        request.setStatus("REJECTED");

        return joinRequestRepository.save(request);
    }

}
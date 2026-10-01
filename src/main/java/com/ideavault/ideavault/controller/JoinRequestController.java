package com.ideavault.ideavault.controller;

import com.ideavault.ideavault.model.JoinRequest;
import com.ideavault.ideavault.service.JoinRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/join-requests")
public class JoinRequestController {

    private final JoinRequestService joinRequestService;

    public JoinRequestController(JoinRequestService joinRequestService) {
        this.joinRequestService = joinRequestService;
    }

    @PostMapping
    public JoinRequest createJoinRequest(@RequestBody JoinRequest request) {
        return joinRequestService.createJoinRequest(request);
    }

    @GetMapping
    public List<JoinRequest> getAllJoinRequests() {
        return joinRequestService.getAllJoinRequests();
    }

    @GetMapping("/idea/{ideaId}")
    public List<JoinRequest> getRequestsForIdea(@PathVariable Long ideaId) {
        return joinRequestService.getRequestsForIdea(ideaId);
    }
    @GetMapping("/user")
    public List<JoinRequest> getRequestsByStudentEmail(@RequestParam String email) {
        return joinRequestService.getRequestsByStudentEmail(email);
    }

    @PutMapping("/{id}/accept")
    public JoinRequest acceptRequest(@PathVariable Long id) {
        return joinRequestService.acceptRequest(id);
    }

    @PutMapping("/{id}/reject")
    public JoinRequest rejectRequest(@PathVariable Long id) {
        return joinRequestService.rejectRequest(id);
    }
}
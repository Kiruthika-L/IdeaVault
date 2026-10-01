package com.ideavault.ideavault.repository;

import com.ideavault.ideavault.model.JoinRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JoinRequestRepository extends JpaRepository<JoinRequest, Long> {

    List<JoinRequest> findByIdeaId(Long ideaId);

    List<JoinRequest> findByStudentEmail(String studentEmail);
}
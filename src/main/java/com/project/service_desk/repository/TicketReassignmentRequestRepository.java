package com.project.service_desk.repository;

import com.project.service_desk.entity.TicketReassignmentRequest;
import com.project.service_desk.enums.ReassignmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketReassignmentRequestRepository extends JpaRepository<TicketReassignmentRequest,Long> {
    List<TicketReassignmentRequest> findByStatus(ReassignmentStatus status);
    boolean existsByTicket_IdAndStatus(Long ticketId, ReassignmentStatus status);}

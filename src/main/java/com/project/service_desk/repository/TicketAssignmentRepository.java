package com.project.service_desk.repository;

import com.project.service_desk.entity.TicketAssignment;
import com.project.service_desk.enums.AssignmentStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketAssignmentRepository extends JpaRepository<TicketAssignment,Long> {
    Optional<TicketAssignment> findByTicket_IdAndStatus(long ticketId, AssignmentStatus status);
    List<TicketAssignment> findByTechnician_EmailOrderByAssignedAtDesc(String email);
    long countByTechnician_EmailAndStatus(String email,AssignmentStatus status);
}

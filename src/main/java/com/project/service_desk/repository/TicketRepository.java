package com.project.service_desk.repository;

import com.project.service_desk.entity.Ticket;
import com.project.service_desk.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket,Long> {
    List<Ticket>findByUserEmail(String email);
    List<Ticket>findByTechnicianEmail(String email);
    List<Ticket>findByTechnicianEmailAndStatus(String email,Status status);
    long countByStatus(Status status);
    long countByTechnicianEmail(String email);
    long countByTechnicianEmailAndStatus(String email, Status status);
    List<Ticket> findByStatus(Status status);

}

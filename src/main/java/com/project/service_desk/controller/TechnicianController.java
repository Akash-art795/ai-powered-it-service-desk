package com.project.service_desk.controller;

import com.project.service_desk.dto.TechnicianDashboardDTO;
import com.project.service_desk.dto.TicketAssignmentResponseDTO;
import com.project.service_desk.dto.TicketResponseDTO;
import com.project.service_desk.service.TechnicianService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/technician")
public class TechnicianController {
    private final TechnicianService service;

    public TechnicianController(TechnicianService service) {
        this.service = service;
    }

    @GetMapping("/dashboard/newly-assigned")
    public ResponseEntity<List<TicketResponseDTO>> newTickets(){
        List<TicketResponseDTO> response = service.newTickets();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dashboard/in-progress")
    public ResponseEntity<List<TicketResponseDTO>>inProgressTickets(){
        List<TicketResponseDTO> response = service.inProgressTickets();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dashboard/resolved")
    public ResponseEntity<List<TicketResponseDTO>>resolvedTickets(){
        List<TicketResponseDTO> response = service.resolvedTickets();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dashboard/summary")
    public ResponseEntity<TechnicianDashboardDTO>summary(){
        TechnicianDashboardDTO response = service.technicianDashboardSummary();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dashboard/assignment-history/{id}")
    public ResponseEntity<List<TicketAssignmentResponseDTO>> assignmentHistory(@PathVariable long id) {
        List<TicketAssignmentResponseDTO> response = service.technicianDashboardHistory(id);
        return ResponseEntity.ok(response);
    }
}

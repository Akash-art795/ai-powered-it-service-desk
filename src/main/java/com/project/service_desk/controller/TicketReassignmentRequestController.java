
package com.project.service_desk.controller;

import com.project.service_desk.dto.ReassignmentRequestDTO;
import com.project.service_desk.dto.ReassignmentResponseDTO;
import com.project.service_desk.service.TicketReassignmentRequestService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TicketReassignmentRequestController {

    private final TicketReassignmentRequestService service;

    public TicketReassignmentRequestController(TicketReassignmentRequestService service) {
        this.service = service;
    }

    @PostMapping("/tickets/reassignment")
    public ResponseEntity<ReassignmentResponseDTO> requestTicketReassignment(@Valid @RequestBody ReassignmentRequestDTO request) {
        return ResponseEntity.ok(service.requestTicketReassignment(request));
    }

    @GetMapping("/admin/reassignment-requests")
    public ResponseEntity<List<ReassignmentResponseDTO>> getPendingTicketRequests() {
        return ResponseEntity.ok(service.getPendingTicketRequests());
    }

    @PatchMapping("/admin/reassignment-requests/{requestId}/approve/{technicianId}")
    public ResponseEntity<ReassignmentResponseDTO> approveTicketReassignment(@PathVariable Long requestId, @PathVariable Integer technicianId) {
        return ResponseEntity.ok(service.approveTicketReassignmentTickets(requestId, technicianId));
    }

    @PatchMapping("/admin/reassignment-requests/{requestId}/reject")
    public ResponseEntity<ReassignmentResponseDTO> rejectTicketReassignment(@PathVariable Long requestId) {
        return ResponseEntity.ok(service.rejectTicketReassignment(requestId));
    }
}

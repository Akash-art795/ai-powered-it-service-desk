package com.project.service_desk.service;

import com.project.service_desk.dto.ReassignmentRequestDTO;
import com.project.service_desk.dto.ReassignmentResponseDTO;
import java.util.List;

public interface TicketReassignmentRequestService {
    ReassignmentResponseDTO requestTicketReassignment(ReassignmentRequestDTO request);
    List<ReassignmentResponseDTO> getPendingTicketRequests();
    ReassignmentResponseDTO approveTicketReassignmentTickets(Long requestId,Integer technicianId);
    ReassignmentResponseDTO rejectTicketReassignment(Long requestId);
}

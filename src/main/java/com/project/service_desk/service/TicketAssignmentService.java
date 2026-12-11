package com.project.service_desk.service;

import com.project.service_desk.dto.TicketAssignmentResponseDTO;

public interface TicketAssignmentService {
    TicketAssignmentResponseDTO assignTicket(long ticketId, Integer technicianId);
}

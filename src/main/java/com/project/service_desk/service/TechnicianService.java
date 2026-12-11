package com.project.service_desk.service;

import com.project.service_desk.dto.TechnicianDashboardDTO;
import com.project.service_desk.dto.TicketAssignmentResponseDTO;
import com.project.service_desk.dto.TicketResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface TechnicianService {
    List<TicketResponseDTO> newTickets();
    List<TicketResponseDTO> inProgressTickets();
    List<TicketResponseDTO> resolvedTickets();
    TechnicianDashboardDTO technicianDashboardSummary();
    List<TicketAssignmentResponseDTO> technicianDashboardHistory(long id);
}

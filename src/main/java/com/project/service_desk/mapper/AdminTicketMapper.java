package com.project.service_desk.mapper;

import com.project.service_desk.dto.AdminTicketResponseDTO;
import com.project.service_desk.entity.Ticket;
import org.springframework.stereotype.Component;

@Component
public class AdminTicketMapper {
    public AdminTicketResponseDTO toAdminResponseDTO(Ticket ticket){
        AdminTicketResponseDTO adminTicketResponse = new AdminTicketResponseDTO();
        adminTicketResponse.setTicketId(ticket.getId());
        adminTicketResponse.setTicketTitle(ticket.getTitle());
        adminTicketResponse.setTicketDescription(ticket.getDescription());
        adminTicketResponse.setTicketCategory(ticket.getCategory());
        adminTicketResponse.setTicketCreatedAt(ticket.getCreatedAt());
        adminTicketResponse.setTicketPriority(ticket.getPriority());
        adminTicketResponse.setTicketStatus(ticket.getStatus());

        adminTicketResponse.setUserId(ticket.getUser().getEmployeeId());
        adminTicketResponse.setUserName(ticket.getUser().getName());
        adminTicketResponse.setUserEmail(ticket.getUser().getEmail());

        if(ticket.getTechnician() != null){
            adminTicketResponse.setTechnicianId(ticket.getTechnician().getEmployeeId());
            adminTicketResponse.setTechnicianName(ticket.getTechnician().getName());
            adminTicketResponse.setTechnicianEmail(ticket.getTechnician().getEmail());
        }

        adminTicketResponse.setWithdrawalApproval(ticket.getWithdrawalApproval());
        adminTicketResponse.setWithdrawReason(ticket.getWithdrawalReason());
        adminTicketResponse.setWithdrawRequestedAt(ticket.getWithdrawalRequestedAt());
        adminTicketResponse.setWithdrawReviewedAt(ticket.getWithdrawalReviewedAt());

        return adminTicketResponse;
    }
}

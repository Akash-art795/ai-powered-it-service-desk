package com.project.service_desk.service;

import com.project.service_desk.dto.AdminDashboardDTO;
import com.project.service_desk.dto.AdminTechnicianResponseDTO;
import com.project.service_desk.dto.AdminTicketResponseDTO;
import com.project.service_desk.dto.AdminUserResponseDTO;
import com.project.service_desk.enums.Roles;
import java.util.List;
import java.util.Set;

public interface AdminService {
    Set<Roles> promoteUserToTechnician(Integer id);
    AdminDashboardDTO adminDashboardSummary();
    List<AdminTicketResponseDTO> getAllTicketsForAdmin();
    List<AdminTechnicianResponseDTO> getAllTechnicians();
    List<AdminTicketResponseDTO> getPendingWithdrawalRequests();
    List<AdminUserResponseDTO> getAllUsers();
    Set<Roles> demoteTechnicianToUser(Integer id);
}

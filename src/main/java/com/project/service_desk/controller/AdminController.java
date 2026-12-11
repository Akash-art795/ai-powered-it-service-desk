package com.project.service_desk.controller;

import com.project.service_desk.dto.AdminDashboardDTO;
import com.project.service_desk.dto.AdminTechnicianResponseDTO;
import com.project.service_desk.dto.AdminTicketResponseDTO;
import com.project.service_desk.dto.AdminUserResponseDTO;
import com.project.service_desk.enums.Roles;
import com.project.service_desk.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AdminService service;
    public AdminController(AdminService service) {
        this.service = service;
    }

    @PatchMapping("/users/{userId}/technician")
    public ResponseEntity<Set<Roles>>updateRoles(@PathVariable Integer userId){
        Set<Roles> roles = service.promoteUserToTechnician(userId);
        return ResponseEntity.ok(roles);
    }
    @GetMapping("/dashboard/summary")
    public ResponseEntity<AdminDashboardDTO>adminDashboardDetails(){
        AdminDashboardDTO result = service.adminDashboardSummary();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/dashboard/tickets")
    public ResponseEntity<List<AdminTicketResponseDTO>>getAllTickets(){
       List <AdminTicketResponseDTO> response = service.getAllTicketsForAdmin();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dashboard/technicians")
    public ResponseEntity<List<AdminTechnicianResponseDTO>> getTechnicianDetails(){
        List<AdminTechnicianResponseDTO> response = service.getAllTechnicians();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dashboard/withdrawal-requests")
    public ResponseEntity<List<AdminTicketResponseDTO>> getAllWithdrawalTickets(){
        List<AdminTicketResponseDTO> response = service.getPendingWithdrawalRequests();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/dashboard/users")
    public ResponseEntity<List<AdminUserResponseDTO>> getUsers(){
        List<AdminUserResponseDTO> response = service.getAllUsers();
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/users/{userId}/technician")
    public ResponseEntity<Set<Roles>> deleteTechnician(@PathVariable Integer userId){
        Set<Roles> response = service.demoteTechnicianToUser(userId);
        return ResponseEntity.ok(response);
    }
}

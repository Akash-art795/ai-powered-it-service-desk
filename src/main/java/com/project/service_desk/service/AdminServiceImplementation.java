package com.project.service_desk.service;

import com.project.service_desk.dto.AdminDashboardDTO;
import com.project.service_desk.dto.AdminTechnicianResponseDTO;
import com.project.service_desk.dto.AdminTicketResponseDTO;
import com.project.service_desk.dto.AdminUserResponseDTO;
import com.project.service_desk.entity.Ticket;
import com.project.service_desk.entity.User;
import com.project.service_desk.enums.AssignmentStatus;
import com.project.service_desk.enums.Roles;
import com.project.service_desk.enums.Status;
import com.project.service_desk.mapper.AdminTechnicianMapper;
import com.project.service_desk.mapper.AdminTicketMapper;
import com.project.service_desk.mapper.AdminUserMapper;
import com.project.service_desk.repository.TicketAssignmentRepository;
import com.project.service_desk.repository.TicketRepository;
import com.project.service_desk.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class AdminServiceImplementation implements AdminService{
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final AdminTicketMapper adminTicketMapper;
    private final AdminTechnicianMapper adminTechnicianMapper;
    private final AdminUserMapper adminUserMapper;
    private final TicketAssignmentRepository ticketAssignmentRepository;

    public AdminServiceImplementation(UserRepository userRepository, TicketRepository ticketRepository, AdminTicketMapper adminTicketMapper, AdminTechnicianMapper adminTechnicianMapper, AdminUserMapper adminUserMapper, TicketAssignmentRepository ticketAssignmentRepository) {
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
        this.adminTicketMapper = adminTicketMapper;
        this.adminTechnicianMapper = adminTechnicianMapper;
        this.adminUserMapper = adminUserMapper;
        this.ticketAssignmentRepository = ticketAssignmentRepository;
    }


    @Override
    public Set<Roles> promoteUserToTechnician(Integer id) {
        Optional<User>userId = userRepository.findById(id);
        if(userId.isEmpty()){
            throw new UsernameNotFoundException("User Not Found");
        }
        Set<Roles> role = userId.get().getRoles();
        if(role.contains(Roles.ADMIN)){
            throw new IllegalStateException("Admin accounts cannot be promoted to Technician");
        }
        if(role.contains(Roles.TECHNICIAN)){
            throw new IllegalStateException("User is already a Technician");
        }

        role.add(Roles.TECHNICIAN);
        userRepository.save(userId.get());
        return role;
    }

    @Override
    public AdminDashboardDTO adminDashboardSummary() {

        long totalUsers = userRepository.countByRolesContaining(Roles.USER);
        long totalTechnicians = userRepository.countByRolesContaining(Roles.TECHNICIAN);
        long totalTickets = ticketRepository.count();
        long pendingTickets = ticketRepository.countByStatus(Status.OPEN);
        long inProgressTickets = ticketRepository.countByStatus(Status.IN_PROGRESS);
        long resolvedTickets = ticketRepository.countByStatus(Status.RESOLVED);

        return new AdminDashboardDTO(
                totalUsers,
                totalTechnicians,
                totalTickets,
                pendingTickets,
                inProgressTickets,
                resolvedTickets
        );
    }

    @Override
    public List<AdminTicketResponseDTO> getAllTicketsForAdmin() {
        List<Ticket> tickets = ticketRepository.findAll();
        return tickets.stream()
                .map(adminTicketMapper :: toAdminResponseDTO)
                .toList();
    }

    @Override
    public List<AdminTechnicianResponseDTO> getAllTechnicians() {

        List<User> technicians = userRepository.findByRolesContaining(Roles.TECHNICIAN);
        List<AdminTechnicianResponseDTO> response = new ArrayList<>();
        for (User tech : technicians) {

            AdminTechnicianResponseDTO dto = adminTechnicianMapper.toAdminTechnicianResponseDTO(tech);
            long totalAssigned = ticketRepository.countByTechnicianEmail(tech.getEmail());
            long inProgress = ticketRepository.countByTechnicianEmailAndStatus(tech.getEmail(), Status.IN_PROGRESS);
            long resolved = ticketRepository.countByTechnicianEmailAndStatus(tech.getEmail(), Status.RESOLVED);

            dto.setTotalAssignedTickets(totalAssigned);
            dto.setInProgressTickets(inProgress);
            dto.setResolvedTickets(resolved);
            response.add(dto);
        }
        return response;
    }

    @Override
    public List<AdminTicketResponseDTO> getPendingWithdrawalRequests() {
        List<Ticket> tickets = ticketRepository.findByStatus(Status.WITHDRAWAL_REQUESTED);
        return tickets.stream()
                .map(adminTicketMapper :: toAdminResponseDTO)
                .toList();
    }

    @Override
    public List<AdminUserResponseDTO> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(adminUserMapper :: toAdminUserResponseDTO)
                .toList();
    }

    @Override
    public Set<Roles> demoteTechnicianToUser(Integer id) {
        Optional<User> userId = userRepository.findById(id);
        if(userId.isEmpty()){
            throw new UsernameNotFoundException("User Not Found");
        }
        Set<Roles> role = userId.get().getRoles();
        if (role.contains(Roles.ADMIN)) {
            throw new IllegalStateException("Admin accounts cannot be demoted");
        }
        if(!role.contains(Roles.TECHNICIAN)){
            throw new IllegalStateException("Only Technicians can be demoted to User");
        }
        long ticketCount = ticketAssignmentRepository.countByTechnician_EmailAndStatus(userId.get().getEmail(),AssignmentStatus.ACTIVE);
        if (ticketCount > 0) {
            throw new IllegalStateException("Technician cannot be demoted while active tickets are assigned");
        }
        role.remove(Roles.TECHNICIAN);
        userRepository.save(userId.get());
        return role;
    }
}

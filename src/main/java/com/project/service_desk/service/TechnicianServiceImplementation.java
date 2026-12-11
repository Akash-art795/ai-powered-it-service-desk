package com.project.service_desk.service;

import com.project.service_desk.dto.TechnicianDashboardDTO;
import com.project.service_desk.dto.TicketAssignmentResponseDTO;
import com.project.service_desk.dto.TicketResponseDTO;
import com.project.service_desk.entity.Ticket;
import com.project.service_desk.entity.TicketAssignment;
import com.project.service_desk.entity.User;
import com.project.service_desk.enums.Roles;
import com.project.service_desk.enums.Status;
import com.project.service_desk.mapper.TicketMapper;
import com.project.service_desk.repository.TicketAssignmentRepository;
import com.project.service_desk.repository.TicketRepository;
import com.project.service_desk.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class TechnicianServiceImplementation implements TechnicianService{
    private final UserRepository user;
    private final TicketRepository repo;
    private final TicketMapper mapper;
    private final TicketAssignmentRepository ticketAssignmentRepository;


    public TechnicianServiceImplementation(UserRepository user, TicketRepository repo, TicketMapper mapper, TicketAssignmentRepository ticketAssignmentRepository) {
        this.user = user;
        this.repo = repo;
        this.mapper = mapper;
        this.ticketAssignmentRepository = ticketAssignmentRepository;
    }


    @Override
    public List<TicketResponseDTO> newTickets() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> technicianDetails = user.findByEmail(email);
        if(technicianDetails.isEmpty()){
            throw new UsernameNotFoundException("No Technician Found");
        }
        Set<Roles> role = technicianDetails.get().getRoles();
        if(!(role.contains(Roles.TECHNICIAN))){
            throw new IllegalStateException("Only Technicians are allowed to access");
        }
        List<Ticket>emailAndStatus = repo.findByTechnicianEmailAndStatus(email, Status.ASSIGNED);
        List<TicketResponseDTO>result = new ArrayList<>();
        for(Ticket ticket : emailAndStatus){
            result.add(mapper.toResponseDTO(ticket));
        }
        return result;
    }

    @Override
    public List<TicketResponseDTO> inProgressTickets() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> technicianDetails = user.findByEmail(email);
        if(technicianDetails.isEmpty()){
            throw new UsernameNotFoundException("No Technician Found");
        }
        Set<Roles> role = technicianDetails.get().getRoles();
        if(!(role.contains(Roles.TECHNICIAN))){
            throw new IllegalStateException("Only Technicians are allowed to access");
        }
        List<Ticket>emailAndStatus = repo.findByTechnicianEmailAndStatus(email,Status.IN_PROGRESS);
        List<TicketResponseDTO>result = new ArrayList<>();
        for(Ticket ticket : emailAndStatus){
            result.add(mapper.toResponseDTO(ticket));
        }
        return result;
    }

    @Override
    public List<TicketResponseDTO> resolvedTickets() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> technicianDetails = user.findByEmail(email);
        if(technicianDetails.isEmpty()){
            throw new UsernameNotFoundException("No Technician Found");
        }
        Set<Roles> role = technicianDetails.get().getRoles();
        if(!(role.contains(Roles.TECHNICIAN))){
            throw new IllegalStateException("Only Technicians are allowed to access");
        }
        List<Ticket>emailAndStatus = repo.findByTechnicianEmailAndStatus(email,Status.RESOLVED);
        List<TicketResponseDTO>result = new ArrayList<>();
        for(Ticket ticket : emailAndStatus){
            result.add(mapper.toResponseDTO(ticket));
        }
        return result;
    }

    @Override
    public TechnicianDashboardDTO technicianDashboardSummary() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User>technician = user.findByEmail(email);
        if(technician.isEmpty()){
            throw new UsernameNotFoundException("No Technician Found");
        }
        Set<Roles>role = technician.get().getRoles();
        if(!role.contains(Roles.TECHNICIAN)){
            throw new IllegalStateException("Only Technicians are allowed to access their Dashboard");
        }
        List<Ticket>totalTickets = repo.findByTechnicianEmail(email);
        List<Ticket>assignedTickets = repo.findByTechnicianEmailAndStatus(email,Status.ASSIGNED);
        List<Ticket>inProgressTickets = repo.findByTechnicianEmailAndStatus(email,Status.IN_PROGRESS);
        List<Ticket>resolvedTickets = repo.findByTechnicianEmailAndStatus(email,Status.RESOLVED);

        long totalTicketCount = totalTickets.size();
        long totalAssignedTicketCount = assignedTickets.size();
        long totalInProgressTicketCount = inProgressTickets.size();
        long totalResolvedTicketCount = resolvedTickets.size();

        TechnicianDashboardDTO result = new TechnicianDashboardDTO();

        result.setTotalTickets(totalTicketCount);
        result.setAssignedTickets(totalAssignedTicketCount);
        result.setInProgressTickets(totalInProgressTicketCount);
        result.setResolvedTickets(totalResolvedTicketCount);

        return result;
    }

    @Override
    public List<TicketAssignmentResponseDTO> technicianDashboardHistory(long id) {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User technician = user.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Technician Not Found"));
        if (!technician.getRoles().contains(Roles.TECHNICIAN)) {
            throw new AccessDeniedException("Technicians are only allowed");
        }
        if (technician.getEmployeeId() != id) {
            throw new AccessDeniedException(
                    "Restricted: You can access only your own assignment history");
        }
        List<TicketAssignment> ticketDetails = ticketAssignmentRepository.findByTechnician_EmailOrderByAssignedAtDesc(email);

        if (ticketDetails.isEmpty()) {
            return new ArrayList<>();
        }
        List<TicketAssignmentResponseDTO> result = new ArrayList<>();
        for (TicketAssignment ticket : ticketDetails) {
            TicketAssignmentResponseDTO dto =
                    new TicketAssignmentResponseDTO(
                            ticket.getAssignedTicketId(),
                            ticket.getTicket().getId(),
                            ticket.getTicket().getTitle(),
                            ticket.getTechnician().getEmployeeId(),
                            ticket.getTechnician().getName(),
                            ticket.getTechnician().getEmail(),
                            ticket.getAssignedBy().getEmployeeId(),
                            ticket.getAssignedBy().getName(),
                            ticket.getAssignedAt(),
                            ticket.getEndedAt(),
                            ticket.getStatus()
                    );
            result.add(dto);
        }
        return result;
    }
}

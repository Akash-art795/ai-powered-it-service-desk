package com.project.service_desk.service;

import com.project.service_desk.dto.ReassignmentRequestDTO;
import com.project.service_desk.dto.ReassignmentResponseDTO;
import com.project.service_desk.entity.Ticket;
import com.project.service_desk.entity.TicketReassignmentRequest;
import com.project.service_desk.entity.User;
import com.project.service_desk.enums.ReassignmentStatus;
import com.project.service_desk.enums.Roles;
import com.project.service_desk.enums.Status;
import com.project.service_desk.exceptionhandling.TicketNotFoundException;
import com.project.service_desk.repository.TicketReassignmentRequestRepository;
import com.project.service_desk.repository.TicketRepository;
import com.project.service_desk.repository.UserRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Transactional
public class TicketReassignmentRequestServiceImplementation implements TicketReassignmentRequestService{
    private final TicketReassignmentRequestRepository reassignmentRequestRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final TicketAssignmentService service;

    public TicketReassignmentRequestServiceImplementation(TicketReassignmentRequestRepository reassignmentRequestRepository, TicketRepository ticketRepository, UserRepository userRepository, TicketAssignmentService service) {
        this.reassignmentRequestRepository = reassignmentRequestRepository;
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.service = service;
    }


    @Override
    public ReassignmentResponseDTO requestTicketReassignment(ReassignmentRequestDTO request) {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User>userDetails = userRepository.findByEmail(email);
        if(userDetails.isEmpty()){
            throw new UsernameNotFoundException("Technician Not Found");
        }
        Set<Roles> role = userDetails.get().getRoles();
        if(!role.contains(Roles.TECHNICIAN)){
            throw new AccessDeniedException("Only Technicians are allowed to perform this operation");
        }
        Optional<Ticket>ticketDetails = ticketRepository.findById(request.getTicketId());
        if(ticketDetails.isEmpty()){
            throw new TicketNotFoundException("Ticket Not Found");
        }
        if(ticketDetails.get().getTechnician() == null){
            throw new IllegalStateException("Technician Not Found");
        }
        if(!ticketDetails.get().getTechnician().getEmail().equals(email)){
            throw new IllegalStateException("This Ticket is not Assigned to this Technician");
        }
        if(!(ticketDetails.get().getStatus().equals(Status.IN_PROGRESS) || ticketDetails.get().getStatus().equals(Status.ASSIGNED))){
            throw new IllegalStateException("Status are not valid");
        }
        if (reassignmentRequestRepository.existsByTicket_IdAndStatus(request.getTicketId(), ReassignmentStatus.PENDING)) {
            throw new IllegalStateException("A Pending Reassignment Request Already Exists for this Ticket");
        }
        TicketReassignmentRequest reassignmentRequest = new TicketReassignmentRequest();
        reassignmentRequest.setTicket(ticketDetails.get());
        reassignmentRequest.setRequestedBy(userDetails.get());
        reassignmentRequest.setReason(request.getReason());
        reassignmentRequest.setStatus(ReassignmentStatus.PENDING);
        reassignmentRequest.setRequestedAt(new Date());
        reassignmentRequest.setReviewedBy(null);
        reassignmentRequest.setReviewedAt(null);
        TicketReassignmentRequest savedRequest = reassignmentRequestRepository.save(reassignmentRequest);
        return new ReassignmentResponseDTO(
                savedRequest.getTicket().getId(),
                savedRequest.getRequestId(),
                savedRequest.getRequestedBy().getEmail(),
                savedRequest.getReason(),
                savedRequest.getRequestedAt(),
                null,
                null,
                savedRequest.getStatus()
        );
    }

    @Override
    public List<ReassignmentResponseDTO> getPendingTicketRequests() {
        List<TicketReassignmentRequest>ticketDetails = reassignmentRequestRepository.findByStatus(ReassignmentStatus.PENDING);
        if(ticketDetails.isEmpty()){
            return new ArrayList<>();
        }
        List<ReassignmentResponseDTO> details = new ArrayList<>();
        for (TicketReassignmentRequest ticket : ticketDetails) {
            details.add(new ReassignmentResponseDTO(
                    ticket.getTicket().getId(),
                    ticket.getRequestId(),
                    ticket.getRequestedBy().getEmail(),
                    ticket.getReason(),
                    ticket.getRequestedAt(),
                    ticket.getReviewedBy() != null ? ticket.getReviewedBy().getEmail() : null,
                    ticket.getReviewedAt(),
                    ticket.getStatus()
            ));
        }
        return details;
    }

    @Override
    public ReassignmentResponseDTO approveTicketReassignmentTickets(Long requestId, Integer technicianId) {
        Optional<TicketReassignmentRequest>ticketDetails = reassignmentRequestRepository.findById(requestId);
        if (ticketDetails.isEmpty()) {
            throw new IllegalStateException("Reassignment Request Not Found");
        }

        TicketReassignmentRequest reassignmentRequest = ticketDetails.get();
        Ticket ticket = reassignmentRequest.getTicket();

        if (ticket.getTechnician() == null || !Objects.equals(ticket.getTechnician().getEmployeeId(), reassignmentRequest.getRequestedBy().getEmployeeId())) {
            throw new IllegalStateException("Reassignment request is outdated. Ticket assignment has changed.");
        }
        if(!(ticketDetails.get().getStatus()==ReassignmentStatus.PENDING)){
            throw new IllegalStateException("Reassignment can be done only for Pending Status");
        }
        Optional<User> technicianDetails = userRepository.findById(technicianId);
        if(technicianDetails.isEmpty()){
            throw new UsernameNotFoundException("Technician Not Found With ID : "+technicianId);
        }
        Set<Roles> role = technicianDetails.get().getRoles();
        if(!(role.contains(Roles.TECHNICIAN))){
            throw new IllegalStateException("Selected user is not a Technician");
        }
        if (Objects.equals(ticketDetails.get().getTicket().getTechnician().getEmployeeId(), technicianDetails.get().getEmployeeId())) {
            throw new IllegalStateException("Ticket is already assigned to this Technician");
        }
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> adminDetails = userRepository.findByEmail(email);

        if (adminDetails.isEmpty()) {
            throw new UsernameNotFoundException("Admin Not Found");
        }

        if (!adminDetails.get().getRoles().contains(Roles.ADMIN)) {
            throw new AccessDeniedException("Only Admin can approve reassignment requests");
        }
        service.assignTicket(ticket.getId(), technicianId);
        reassignmentRequest.setStatus(ReassignmentStatus.APPROVED);
        reassignmentRequest.setReviewedBy(adminDetails.get());
        reassignmentRequest.setReviewedAt(new Date());
        TicketReassignmentRequest savedRequest = reassignmentRequestRepository.save(reassignmentRequest);

        return new ReassignmentResponseDTO(
                savedRequest.getTicket().getId(),
                savedRequest.getRequestId(),
                savedRequest.getRequestedBy().getEmail(),
                savedRequest.getReason(),
                savedRequest.getRequestedAt(),
                savedRequest.getReviewedBy().getEmail(),
                savedRequest.getReviewedAt(),
                savedRequest.getStatus()
        );
    }

    @Override
    public ReassignmentResponseDTO rejectTicketReassignment(Long requestId) {
        Optional<TicketReassignmentRequest>ticketDetails = reassignmentRequestRepository.findById(requestId);
        if(ticketDetails.isEmpty()){
            throw new IllegalStateException("No Request Found");
        }
        ReassignmentStatus status = ticketDetails.get().getStatus();
        if(!status.equals(ReassignmentStatus.PENDING)){
            throw new IllegalStateException("Invalid Request Status");
        }
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User>userDetails = userRepository.findByEmail(email);
        if(userDetails.isEmpty()){
            throw new UsernameNotFoundException("Admin Not Found");
        }
        Set<Roles>role = userDetails.get().getRoles();
        if(!role.contains(Roles.ADMIN)){
            throw new IllegalStateException("Only Admins are Allowed");
        }
        TicketReassignmentRequest ticket = ticketDetails.get();
        ticket.setStatus(ReassignmentStatus.REJECTED);
        ticket.setReviewedBy(userDetails.get());
        ticket.setReviewedAt(new Date());

        TicketReassignmentRequest savedRequest = reassignmentRequestRepository.save(ticket);
        return new ReassignmentResponseDTO(
                savedRequest.getTicket().getId(),
                savedRequest.getRequestId(),
                savedRequest.getRequestedBy().getEmail(),
                savedRequest.getReason(),
                savedRequest.getRequestedAt(),
                savedRequest.getReviewedBy().getEmail(),
                savedRequest.getReviewedAt(),
                savedRequest.getStatus()
        );
    }
}

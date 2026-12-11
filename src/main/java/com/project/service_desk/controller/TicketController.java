package com.project.service_desk.controller;

import com.project.service_desk.dto.*;
import com.project.service_desk.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TicketController {
    private final TicketService service;
    TicketController(TicketService service){
        this.service = service;
    }

    @GetMapping("/tickets")
    public List<TicketResponseDTO> getAllTickets(){
        return service.getAllTickets();
    }

    @PostMapping("/tickets")
    @ResponseStatus(HttpStatus.CREATED)
    public TicketResponseDTO createTicket(@Valid @RequestBody TicketRequestDTO request){
        return service.createTicket(request);
    }

    @GetMapping("/tickets/{id}")
    public ResponseEntity<TicketResponseDTO>getTicketById(@PathVariable(name = "id") long id){
        TicketResponseDTO response = service.getTicketById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/tickets/{id}")
    public ResponseEntity<TicketResponseDTO>updateTicket(@PathVariable(name = "id") long id , @Valid @RequestBody TicketRequestDTO request){
        TicketResponseDTO response = service.updateTicket(id,request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/tickets/{id}/status")
    public ResponseEntity<TicketResponseDTO>updateTicketStatus(@PathVariable(name = "id") long id , @Valid @RequestBody TicketStatusUpdateDTO statusDTO){
        TicketResponseDTO response = service.updateTicketByStatus(id,statusDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/tickets/{id}")
    public ResponseEntity<Void> deleteTicketById(@PathVariable(name = "id") long id){
        service.deleteTicketById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/tickets/{id}/withdraw")
    public ResponseEntity<TicketResponseDTO>withdrawalTicket(@PathVariable(name = "id") long id,@Valid @RequestBody TicketWithdrawalDTO withdrawalDTO){
       TicketResponseDTO withdrawal =  service.withdrawTicket(id,withdrawalDTO);
        return ResponseEntity.ok(withdrawal);
    }

    @PatchMapping("/tickets/{id}/withdraw/approve")
    public ResponseEntity<TicketResponseDTO>withdrawalApproval(@PathVariable(name = "id") long id){
        TicketResponseDTO withdrawal = service.approveWithdrawal(id);
        return ResponseEntity.ok(withdrawal);
    }

    @PatchMapping("/tickets/{id}/withdraw/reject")
    public ResponseEntity<TicketResponseDTO>withdrawalReject(@PathVariable(name = "id") long id){
        TicketResponseDTO withdrawal = service.rejectWithdrawal(id);
        return ResponseEntity.ok(withdrawal);
    }

     @PatchMapping("/tickets/{id}/startWork")
    public ResponseEntity<TicketResponseDTO>technicianWork(@PathVariable long id){
        return ResponseEntity.ok(service.technicianWork(id));
    }

    @PatchMapping("/tickets/{id}/resolve")
    public ResponseEntity<TicketResponseDTO>technicianResolve(@PathVariable long id){
        return ResponseEntity.ok(service.resolveTicket(id));
    }
}

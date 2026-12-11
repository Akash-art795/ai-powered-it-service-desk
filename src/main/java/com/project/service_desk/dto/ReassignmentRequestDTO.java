package com.project.service_desk.dto;

public class ReassignmentRequestDTO {

   private Long ticketId;
   private String reason;

   public ReassignmentRequestDTO(Long ticketId,String reason){
       this.ticketId = ticketId;
       this.reason = reason;
   }

    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public ReassignmentRequestDTO(){

    }
}

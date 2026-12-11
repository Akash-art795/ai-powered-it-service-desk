package com.project.service_desk.dto;

public class AdminTechnicianResponseDTO {
    private Integer technicianId;
    private String technicianName;
    private String technicianEmail;

    private long totalAssignedTickets;
    private long inProgressTickets;
    private long resolvedTickets;

    public AdminTechnicianResponseDTO(Integer technicianId, String technicianName, String technicianEmail, long totalAssignedTickets, long inProgressTickets, long resolvedTickets) {
        this.technicianId = technicianId;
        this.technicianName = technicianName;
        this.technicianEmail = technicianEmail;
        this.totalAssignedTickets = totalAssignedTickets;
        this.inProgressTickets = inProgressTickets;
        this.resolvedTickets = resolvedTickets;
    }

    public AdminTechnicianResponseDTO() {
    }

    public Integer getTechnicianId() {
        return technicianId;
    }

    public void setTechnicianId(Integer technicianId) {
        this.technicianId = technicianId;
    }

    public String getTechnicianName() {
        return technicianName;
    }

    public void setTechnicianName(String technicianName) {
        this.technicianName = technicianName;
    }

    public String getTechnicianEmail() {
        return technicianEmail;
    }

    public void setTechnicianEmail(String technicianEmail) {
        this.technicianEmail = technicianEmail;
    }

    public long getTotalAssignedTickets() {
        return totalAssignedTickets;
    }

    public void setTotalAssignedTickets(long totalAssignedTickets) {
        this.totalAssignedTickets = totalAssignedTickets;
    }

    public long getInProgressTickets() {
        return inProgressTickets;
    }

    public void setInProgressTickets(long inProgressTickets) {
        this.inProgressTickets = inProgressTickets;
    }

    public long getResolvedTickets() {
        return resolvedTickets;
    }

    public void setResolvedTickets(long resolvedTickets) {
        this.resolvedTickets = resolvedTickets;
    }
}

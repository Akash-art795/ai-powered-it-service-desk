package com.project.service_desk.dto;

public class TechnicianDashboardDTO {
    private long totalTickets;
    private long assignedTickets;
    private long inProgressTickets;
    private long resolvedTickets;

    public TechnicianDashboardDTO(long totalTickets, long assignedTickets, long inProgressTickets, long resolvedTickets) {
        this.totalTickets = totalTickets;
        this.assignedTickets = assignedTickets;
        this.inProgressTickets = inProgressTickets;
        this.resolvedTickets = resolvedTickets;
    }

    public long getTotalTickets() {
        return totalTickets;
    }

    public void setTotalTickets(long totalTickets) {
        this.totalTickets = totalTickets;
    }

    public long getAssignedTickets() {
        return assignedTickets;
    }

    public void setAssignedTickets(long assignedTickets) {
        this.assignedTickets = assignedTickets;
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

    public TechnicianDashboardDTO() {
    }
}

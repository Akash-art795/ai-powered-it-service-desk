package com.project.service_desk.dto;

public class AdminDashboardDTO {
    private long totalUsers;
    private long totalTechnicians;
    private long totalTickets;
    private long pendingTickets;
    private long inProgressTickets;
    private long resolvedTickets;

    public AdminDashboardDTO() {
    }

    public AdminDashboardDTO(long totalUsers, long totalTechnicians, long totalTickets, long pendingTickets, long inProgressTickets, long resolvedTickets) {
        this.totalUsers = totalUsers;
        this.totalTechnicians = totalTechnicians;
        this.totalTickets = totalTickets;
        this.pendingTickets = pendingTickets;
        this.inProgressTickets = inProgressTickets;
        this.resolvedTickets = resolvedTickets;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalTechnicians() {
        return totalTechnicians;
    }

    public void setTotalTechnicians(long totalTechnicians) {
        this.totalTechnicians = totalTechnicians;
    }

    public long getTotalTickets() {
        return totalTickets;
    }

    public void setTotalTickets(long totalTickets) {
        this.totalTickets = totalTickets;
    }

    public long getPendingTickets() {
        return pendingTickets;
    }

    public void setPendingTickets(long pendingTickets) {
        this.pendingTickets = pendingTickets;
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

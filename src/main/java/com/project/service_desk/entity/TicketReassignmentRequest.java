package com.project.service_desk.entity;

import com.project.service_desk.enums.ReassignmentStatus;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "ticket_reassignment_requests")
public class TicketReassignmentRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Request_ID")
    private Long requestId;

    @ManyToOne
    @JoinColumn(name = "ticket_id", referencedColumnName = "ID",nullable = false)
    private Ticket ticket;

    @ManyToOne
    @JoinColumn(name = "requested_by", referencedColumnName = "ID",nullable = false)
    private User requestedBy;

    @Column(nullable = false,name = "Reason")
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "Reassignment_Status")
    private ReassignmentStatus status = ReassignmentStatus.PENDING;

    @Column(name = "Requested_Time",nullable = false)
    private Date requestedAt;

    @ManyToOne
    @JoinColumn(name = "reviewed_by", referencedColumnName = "ID")
    private User reviewedBy;

    @Column(name = "Reviewed_Time")
    private Date reviewedAt;

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public User getRequestedBy() {
        return requestedBy;
    }

    public void setRequestedBy(User requestedBy) {
        this.requestedBy = requestedBy;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public ReassignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ReassignmentStatus status) {
        this.status = status;
    }

    public Date getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(Date requestedAt) {
        this.requestedAt = requestedAt;
    }

    public User getReviewedBy() {
        return reviewedBy;
    }

    public void setReviewedBy(User reviewedBy) {
        this.reviewedBy = reviewedBy;
    }

    public Date getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(Date reviewedAt) {
        this.reviewedAt = reviewedAt;
    }
}
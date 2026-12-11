package com.project.service_desk.dto;

import com.project.service_desk.enums.ReassignmentStatus;
import com.project.service_desk.enums.Status;

import java.util.Date;

public class ReassignmentResponseDTO {
    private Long ticketId;
    private Long requestId;
    private String requestedBy;
    private String reason;
    private Date requestedAt;
    private String reviewedBy;
    private Date reviewedAt;
    private ReassignmentStatus status;

    public ReassignmentResponseDTO(Long ticketId, Long requestId, String requestedBy, String reason, Date requestedAt, String reviewedBy, Date reviewedAt, ReassignmentStatus status) {
        this.ticketId = ticketId;
        this.requestId = requestId;
        this.requestedBy = requestedBy;
        this.reason = reason;
        this.requestedAt = requestedAt;
        this.reviewedBy = reviewedBy;
        this.reviewedAt = reviewedAt;
        this.status = status;
    }

    public Long getTicketId() {
        return ticketId;
    }

    public void setTicketId(Long ticketId) {
        this.ticketId = ticketId;
    }

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public String getRequestedBy() {
        return requestedBy;
    }

    public void setRequestedBy(String requestedBy) {
        this.requestedBy = requestedBy;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Date getRequestedAt() {
        return requestedAt;
    }

    public void setRequestedAt(Date requestedAt) {
        this.requestedAt = requestedAt;
    }

    public String getReviewedBy() {
        return reviewedBy;
    }

    public void setReviewedBy(String reviewedBy) {
        this.reviewedBy = reviewedBy;
    }

    public Date getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(Date reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public ReassignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ReassignmentStatus status) {
        this.status = status;
    }

    public ReassignmentResponseDTO() {
    }
}

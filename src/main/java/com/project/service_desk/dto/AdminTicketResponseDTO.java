package com.project.service_desk.dto;

import com.project.service_desk.enums.Priority;
import com.project.service_desk.enums.Status;

import java.util.Date;

public class AdminTicketResponseDTO {
    private long ticketId;
    private String ticketTitle;
    private String ticketDescription;
    private String ticketCategory;
    private Priority ticketPriority;
    private Status ticketStatus;
    private Date ticketCreatedAt;

    private Integer userId;
    private String userName;
    private String userEmail;

    private String withdrawReason;
    private Date withdrawRequestedAt;
    private Date withdrawReviewedAt;
    private Boolean withdrawalApproval;

    private Integer technicianId;
    private String technicianName;
    private String technicianEmail;


    public AdminTicketResponseDTO(long ticketId, String ticketTitle, String ticketDescription, String ticketCategory, Priority ticketPriority, Status ticketStatus, Date ticketCreatedAt, Integer userId, String userName, String userEmail, String withdrawReason, Date withdrawRequestedAt, Date withdrawReviewedAt, Boolean withdrawalApproval, Integer technicianId, String technicianName, String technicianEmail) {
        this.ticketId = ticketId;
        this.ticketTitle = ticketTitle;
        this.ticketDescription = ticketDescription;
        this.ticketCategory = ticketCategory;
        this.ticketPriority = ticketPriority;
        this.ticketStatus = ticketStatus;
        this.ticketCreatedAt = ticketCreatedAt;
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.withdrawReason = withdrawReason;
        this.withdrawRequestedAt = withdrawRequestedAt;
        this.withdrawReviewedAt = withdrawReviewedAt;
        this.withdrawalApproval = withdrawalApproval;
        this.technicianId = technicianId;
        this.technicianName = technicianName;
        this.technicianEmail = technicianEmail;
    }

    public AdminTicketResponseDTO() {
    }

    public long getTicketId() {
        return ticketId;
    }

    public void setTicketId(long ticketId) {
        this.ticketId = ticketId;
    }

    public String getTicketTitle() {
        return ticketTitle;
    }

    public void setTicketTitle(String ticketTitle) {
        this.ticketTitle = ticketTitle;
    }

    public String getTicketDescription() {
        return ticketDescription;
    }

    public void setTicketDescription(String ticketDescription) {
        this.ticketDescription = ticketDescription;
    }

    public String getTicketCategory() {
        return ticketCategory;
    }

    public void setTicketCategory(String ticketCategory) {
        this.ticketCategory = ticketCategory;
    }

    public Priority getTicketPriority() {
        return ticketPriority;
    }

    public void setTicketPriority(Priority ticketPriority) {
        this.ticketPriority = ticketPriority;
    }

    public Status getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(Status ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    public Date getTicketCreatedAt() {
        return ticketCreatedAt;
    }

    public void setTicketCreatedAt(Date ticketCreatedAt) {
        this.ticketCreatedAt = ticketCreatedAt;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getWithdrawReason() {
        return withdrawReason;
    }

    public void setWithdrawReason(String withdrawReason) {
        this.withdrawReason = withdrawReason;
    }

    public Date getWithdrawRequestedAt() {
        return withdrawRequestedAt;
    }

    public void setWithdrawRequestedAt(Date withdrawRequestedAt) {
        this.withdrawRequestedAt = withdrawRequestedAt;
    }

    public Date getWithdrawReviewedAt() {
        return withdrawReviewedAt;
    }

    public void setWithdrawReviewedAt(Date withdrawReviewedAt) {
        this.withdrawReviewedAt = withdrawReviewedAt;
    }

    public Boolean getWithdrawalApproval() {
        return withdrawalApproval;
    }

    public void setWithdrawalApproval(Boolean withdrawalApproval) {
        this.withdrawalApproval = withdrawalApproval;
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
}

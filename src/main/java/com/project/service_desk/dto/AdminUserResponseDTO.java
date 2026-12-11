package com.project.service_desk.dto;

import com.project.service_desk.enums.Roles;

import java.util.Set;

public class AdminUserResponseDTO {
    private String userName;
    private long userId;
    private String userEmail;
    private Set<Roles> userRole;

    public AdminUserResponseDTO() {
    }

    public AdminUserResponseDTO(String userName, long userId, String userEmail, Set<Roles> userRole) {
        this.userName = userName;
        this.userId = userId;
        this.userEmail = userEmail;
        this.userRole = userRole;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Set<Roles> getUserRole() {
        return userRole;
    }

    public void setUserRole(Set<Roles> userRole) {
        this.userRole = userRole;
    }
}

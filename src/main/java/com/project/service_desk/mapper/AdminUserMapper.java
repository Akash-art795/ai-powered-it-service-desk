package com.project.service_desk.mapper;

import com.project.service_desk.dto.AdminUserResponseDTO;
import com.project.service_desk.entity.User;
import org.springframework.stereotype.Component;

@Component
public class AdminUserMapper {
    public AdminUserResponseDTO toAdminUserResponseDTO(User user){
        AdminUserResponseDTO adminUserResponseDTO = new AdminUserResponseDTO();
        adminUserResponseDTO.setUserId(user.getEmployeeId());
        adminUserResponseDTO.setUserName(user.getName());
        adminUserResponseDTO.setUserEmail(user.getEmail());
        adminUserResponseDTO.setUserRole(user.getRoles());

        return adminUserResponseDTO;
    }
}

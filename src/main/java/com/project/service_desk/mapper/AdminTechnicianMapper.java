package com.project.service_desk.mapper;

import com.project.service_desk.dto.AdminTechnicianResponseDTO;
import com.project.service_desk.entity.User;
import org.springframework.stereotype.Component;

@Component
public class AdminTechnicianMapper {
    public AdminTechnicianResponseDTO toAdminTechnicianResponseDTO(User user){
        AdminTechnicianResponseDTO adminTechnicianResponse = new AdminTechnicianResponseDTO();
        adminTechnicianResponse.setTechnicianId(user.getEmployeeId());
        adminTechnicianResponse.setTechnicianName(user.getName());
        adminTechnicianResponse.setTechnicianEmail(user.getEmail());
        return adminTechnicianResponse;
    }
}

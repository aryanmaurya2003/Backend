package com.project.cloudKeeper.record;

import com.project.cloudKeeper.entity.User;
import lombok.Data;

@Data
public class LoginResponseDTO {
    private String jwt;
    private String message;
    private UserResponseDTO userResponseDTO;
    private boolean success=false;
}

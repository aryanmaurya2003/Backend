package com.project.cloudKeeper.service;

import com.project.cloudKeeper.entity.User;
import com.project.cloudKeeper.record.LoginResponseDTO;
import com.project.cloudKeeper.record.UserDTO;
import com.project.cloudKeeper.record.UserResponseDTO;
import com.project.cloudKeeper.record.loginRequestDTO;
import com.project.cloudKeeper.repository.UserRepository;
import com.project.cloudKeeper.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtUtils jwtUtils;
    private UserDTO userDTO;


    @Autowired
    private AuthenticationManager authenticationManager;

    public LoginResponseDTO verifyUser(loginRequestDTO user) {


        LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        User authenticatedUser = (User) authentication.getPrincipal();
        System.out.println("auth"+authenticatedUser);

        String jwtToken = jwtUtils.jwtsToken(authenticatedUser);
        loginResponseDTO.setJwt(jwtToken);
        loginResponseDTO.setSuccess(true);
        loginResponseDTO.setUserResponseDTO(new UserResponseDTO(authenticatedUser));
        loginResponseDTO.setMessage("Login successful");
        return loginResponseDTO;
    }
}

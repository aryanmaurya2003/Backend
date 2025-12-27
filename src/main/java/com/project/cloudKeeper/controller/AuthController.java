package com.project.cloudKeeper.controller;

import com.project.cloudKeeper.record.*;
import com.project.cloudKeeper.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("")
    public ResponseEntity<LoginResponseDTO> loginUserData(@Valid @RequestBody loginRequestDTO user){
        LoginResponseDTO userDTO = authService.verifyUser(user);
        return new ResponseEntity<>(userDTO, HttpStatus.OK);
    }
}

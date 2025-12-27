package com.project.cloudKeeper.controller;

import com.project.cloudKeeper.entity.User;
import com.project.cloudKeeper.record.CreateUserDTO;
import com.project.cloudKeeper.record.UserDTO;

import com.project.cloudKeeper.service.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.awt.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserServices userServices;

    //    get user List controller
    @GetMapping("")
    public ResponseEntity<UserDTO> getAllUserController() {

        UserDTO allUserList = userServices.getAllUser();
        if (allUserList.getUserResponse() != null && !((List<?>) allUserList.getUserResponse()).isEmpty()) {
            return new ResponseEntity<>(allUserList, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(allUserList, HttpStatus.NOT_FOUND);
        }
    }

    //create user controller
    @PostMapping("")
    public ResponseEntity<UserDTO> createUserController(@RequestBody CreateUserDTO data) {
        data.getFormData().setPassword("Aryan@123");
        System.out.println("the password" + data);
        ;
        UserDTO userDTO = userServices.createUser(data);
        System.out.println("is user success or not -----" + userDTO.isSuccess());
        if (!userDTO.isSuccess()) {
            return new ResponseEntity<>(userDTO, HttpStatus.CONFLICT);
        }
        return new ResponseEntity<>(userDTO, HttpStatus.OK);
    }


    //    getUserBYID
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        UserDTO userDTO = userServices.getUserById(id);
        if ((userDTO.getUserResponse()) == null) {
            return new ResponseEntity<>(userDTO, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(userDTO, HttpStatus.ACCEPTED);
    }

    @PutMapping("/edit")
    public ResponseEntity<UserDTO> updateUser(@RequestBody CreateUserDTO user) {
        System.out.println("the user is this if you know    --------" + user);
        UserDTO userDTO = userServices.updateUser(user);
        return new ResponseEntity<>(userDTO, HttpStatus.OK);
    }


    @DeleteMapping("/delete")
    public ResponseEntity<UserDTO> deleteUser(@RequestBody Map<String, Long> request) {
        Long id = request.get("id");
        System.out.println("the user id is: " + id);
        UserDTO deletedUser = new UserDTO();

        try {
            deletedUser = userServices.deleteUser(id);
            return new ResponseEntity<>(deletedUser, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            deletedUser.setMessage(e.getMessage());
            return new ResponseEntity<>(deletedUser, HttpStatus.NOT_FOUND);
        }
    }


}

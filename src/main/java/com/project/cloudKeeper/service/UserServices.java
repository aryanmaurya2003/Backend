package com.project.cloudKeeper.service;

import com.project.cloudKeeper.customException.UserAlreadyExistException;
import com.project.cloudKeeper.entity.Account;
import com.project.cloudKeeper.entity.User;
import com.project.cloudKeeper.record.CreateUserDTO;
import com.project.cloudKeeper.record.UserDTO;
import com.project.cloudKeeper.record.UserResponseDTO;
import com.project.cloudKeeper.repository.AccountRepository;
import com.project.cloudKeeper.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UserServices {
    private final UserRepository userRepository;
    private  final AccountRepository accountRepository;
    private PasswordEncoder passwordEncoder;


    UserServices(UserRepository userRepository, PasswordEncoder passwordEncoder, AccountRepository accountRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.accountRepository =accountRepository;
    }

    public UserDTO getAllUser() {
        List<UserResponseDTO> UserList = new ArrayList<>();
        List<User> allUser = userRepository.findAll();
        UserDTO userDTO = new UserDTO();
        for (User user : allUser) {
            UserResponseDTO userResponse = new UserResponseDTO(user);
            UserList.add(userResponse);
        }
        userDTO.setUserResponse(UserList);
        userDTO.setMessage("Users find successfully");
        return userDTO;
    }


//    public UserDTO createUser(User data) {
//        UserDTO userdata = new UserDTO();
//        if (data.getPassword() != null && data.getRole() != null && data.getLastName() != null && data.getFirstName() != null && data.getEmail() != null) {
//
//            Optional<User> isUserExist = userRepository.findByEmail(data.getEmail());
//            if (isUserExist.isPresent()) {
//
//                throw new UserAlreadyExistException("user Already exit");
//            }
//            data.setPassword(passwordEncoder.encode(data.getPassword()));
//            User NewUser = userRepository.save(data);
//            userdata.setMessage("user Created Successfully");
//            userdata.setSuccess(true);
//        } else {
//            userdata.setMessage("All fields are compulsory");
//        }
//        return userdata;
//    }

    public UserDTO createUser(CreateUserDTO data) {
        UserDTO userdata = new UserDTO();
        if (data.getFormData().getPassword() != null && data.getFormData().getRole() != null && data.getFormData().getLastName() != null && data.getFormData().getFirstName() != null && data.getFormData().getEmail() != null) {

            Optional<User> isUserExist = userRepository.findByEmail(data.getFormData().getEmail());
            if (isUserExist.isPresent()) {
                throw new UserAlreadyExistException("user Already exit");
            }

            data.getFormData().setPassword(passwordEncoder.encode(data.getFormData().getPassword()));
            System.out.println("--------------------------------------------------------------"+data.getFormData().getEmail());
            User NewUser = userRepository.save(data.getFormData());
            List<Account> allAccount=accountRepository.findAllById(data.getAssignedList());
            System.out.println("User created - ID: " + NewUser.getId() + ", Email: " + NewUser.getEmail() + ", Name: " + NewUser.getFirstName() + " " + NewUser.getLastName());
           if(NewUser.getAccount()==null){
               NewUser.setAccount(new ArrayList<>());
           }
            NewUser.getAccount().addAll(allAccount);
            userRepository.save(NewUser);
            System.out.println("the new use is th"+ NewUser);
            userdata.setMessage("user Created Successfully");
            userdata.setSuccess(true);
        } else {
            userdata.setMessage("All fields are compulsory");
        }
        return userdata;
    }


    public UserDTO getUserById(Long data) {
        Optional<User> userinfo = userRepository.findById(data);
        UserDTO userDTO = new UserDTO();
        if (userinfo.isPresent()) {
            User userData = userinfo.get();
            UserResponseDTO userResponse = new UserResponseDTO(userData);
            userDTO.setUserResponse(userResponse);
            userDTO.setMessage("user data found successfully");

        } else {
            userDTO.setMessage("user not found");
        }
        return userDTO;

    }


    public UserDTO updateUser(CreateUserDTO user) {
        Optional<User> userInfo = userRepository.findById(user.getFormData().getId());
        UserDTO userDTO = new UserDTO();
        if (userInfo.isEmpty()) {
            throw new UsernameNotFoundException("user NOT found");
        }

        User existingUser = userInfo.get();
        User user1 = existingUser.builder().id(user.getFormData().getId()).email(user.getFormData().getEmail()).firstName(user.getFormData().getFirstName()).password(existingUser.getPassword()).lastName(user.getFormData().getLastName()).role(user.getFormData().getRole()).build();
        User updateduser = userRepository.save(user1);

        List<Account> allAccoutList =accountRepository.findAllById(user.getAssignedList());
        if(updateduser.getAccount()==null){
            updateduser.setAccount(new ArrayList<>());
        }
        updateduser.getAccount().addAll(allAccoutList);
        userRepository.save(updateduser);
        UserResponseDTO userResponseDTO = new UserResponseDTO(updateduser);
        userDTO.setUserResponse(userResponseDTO);
        userDTO.setMessage("user Updated Successfully");
        return userDTO;
    }


    public UserDTO deleteUser(Long id) {
        try {
            UserDTO userDTO = new UserDTO();
            userRepository.deleteById(id);
            userDTO.setMessage("User Deleted Successfully");
            return userDTO;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("User Not exist");
        }
    }


}


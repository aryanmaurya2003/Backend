package com.project.cloudKeeper.controller;


import com.project.cloudKeeper.entity.Account;
import com.project.cloudKeeper.record.AccountDTO;
import com.project.cloudKeeper.record.AccountList;
import com.project.cloudKeeper.record.SuccessResponse;
import com.project.cloudKeeper.record.userAccountRequestDTO;
import com.project.cloudKeeper.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountController {
private AccountService accountService;
    AccountController(AccountService accountService){
        this.accountService=accountService;
    }

    @PostMapping("")
    public ResponseEntity<SuccessResponse> createAccount(@RequestBody Account account){

        SuccessResponse accountCreated=accountService.createAccount(account);

        return new ResponseEntity<>(accountCreated, HttpStatus.OK);

    }

    @GetMapping("")
    public ResponseEntity<AccountList> getAllAccoutList(){
        AccountList accountList=accountService.allAccoutList();
        return new ResponseEntity<>(accountList,HttpStatus.OK);
    }

    @PostMapping("/addUserAccount")
    public ResponseEntity<SuccessResponse> addUserAccount(@RequestBody userAccountRequestDTO Data){
        System.out.println("the data is coming is this"+Data);
        SuccessResponse mappingCreated=accountService.addUserAccountMapping(Data);
       return new ResponseEntity<>(mappingCreated,HttpStatus.OK);
    }

    @GetMapping("/getUserAccount/{id}")
    public ResponseEntity<AccountList> addUserAccount(@PathVariable Long id){
        System.out.println("the data is coming is this"+id);
        AccountList mappingCreated=accountService.getUserAccount(id);
        return new ResponseEntity<>(mappingCreated,HttpStatus.OK);
    }
}

package com.project.cloudKeeper.service;

import com.project.cloudKeeper.customException.AccountAlreadyExistException;
import com.project.cloudKeeper.entity.Account;
import com.project.cloudKeeper.entity.User;
import com.project.cloudKeeper.record.AccountDTO;
import com.project.cloudKeeper.record.AccountList;
import com.project.cloudKeeper.record.SuccessResponse;
import com.project.cloudKeeper.record.userAccountRequestDTO;
import com.project.cloudKeeper.repository.AccountRepository;
import com.project.cloudKeeper.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserRepository userRepository;

    public SuccessResponse createAccount(Account account) {
        System.out.println("the acocunt information is this" + account);
        if (account.getAccountName() == null && account.getAwsid() == null && account.getARN_Name() == null) {
            throw new IllegalArgumentException("All feilds are compulsory");
        }
        Optional<Account> existingAccount = accountRepository.findByAwsid(account.getAwsid());

        if (existingAccount.isPresent()) {
            throw new AccountAlreadyExistException("User Already Exist ");
        }
        accountRepository.save(account);
        SuccessResponse successResponse = new SuccessResponse("Account Created SucessFully", true);
        return successResponse;

    }


    public AccountList allAccoutList() {
        AccountList accountList = new AccountList();
        List<AccountDTO> allAccount = new ArrayList<>();

        List<Account> allAccoutList = accountRepository.findAll();

        for (Account all : allAccoutList) {
            AccountDTO accountDTO = new AccountDTO();
            accountDTO.setAccountName(all.getAccountName());
            accountDTO.setARN_Name(all.getARN_Name());
            accountDTO.setAWS_ID(all.getAwsid());
            allAccount.add(accountDTO);
        }
        accountList.setAccounts(allAccount);
        accountList.setMessage("Successfully get the data");


        return accountList;
    }

    public SuccessResponse addUserAccountMapping(userAccountRequestDTO mapping) {
        User user = userRepository.findById(mapping.getUserid()).orElseThrow(() -> new UsernameNotFoundException("user Not found"));
        List<Account> accountList = accountRepository.findAllById(mapping.getAccountid());
        System.out.println(user + " helo  " + accountList);
        user.getAccount().addAll(accountList);
        userRepository.save(user);
        SuccessResponse successResponse = new SuccessResponse("added successfully", true);
        return successResponse;
    }

    public AccountList getUserAccount(Long id) {
        AccountList accountList = new AccountList();
        List<AccountDTO> userAccountList = new ArrayList<>();
        if (id == null) {
            throw new IllegalArgumentException("Please select any user");
        }

        User user = userRepository.findById(id).orElseThrow(() -> new UsernameNotFoundException("user not found"));
        List<Account> userAccount = user.getAccount();

        for (Account acc : userAccount) {
            AccountDTO accountDTO = new AccountDTO();
            accountDTO.setId(acc.getId());
            accountDTO.setAccountName(acc.getAccountName());
            accountDTO.setARN_Name(acc.getARN_Name());
            accountDTO.setAWS_ID(acc.getAwsid());
            userAccountList.add(accountDTO);
        }

        accountList.setAccounts(userAccountList);
        accountList.setMessage("User data send successfully");

        return accountList;

    }

}

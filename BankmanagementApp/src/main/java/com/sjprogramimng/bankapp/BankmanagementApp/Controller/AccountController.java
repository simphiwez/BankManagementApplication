package com.sjprogramimng.bankapp.BankmanagementApp.Controller;


import com.sjprogramimng.bankapp.BankmanagementApp.Entity.Account;
import com.sjprogramimng.bankapp.BankmanagementApp.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class AccountController {


    @Autowired
    AccountService service;

    //create account
    @PostMapping("/create")
    public ResponseEntity<Account> creatAccount(@RequestBody Account account){

        Account creatAccount = service.createAccount(account);

        return ResponseEntity.status(HttpStatus.CREATED).body(creatAccount);

    }
}

package com.sjprogramimng.bankapp.BankmanagementApp.Service;

import com.sjprogramimng.bankapp.BankmanagementApp.Entity.Account;
import com.sjprogramimng.bankapp.BankmanagementApp.Repo.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService{

    @Autowired
    AccountRepository repo;

    @Override
    public Account createAccount(Account acccount) {

        Account account_save = repo.save(acccount);
        return account_save;
    }

    @Override
    public Account getAccountDetailsByAccountNumber(long accountNumber) {
        return null;
    }

    @Override
    public List<Account> getAllAccountDetails() {
        return List.of();
    }

    @Override
    public Account depositAmount(long accountNumber, Double amount) {
        return null;
    }

    @Override
    public Account withdrawAmount(long accountNumber, Double amount) {
        return null;
    }

    @Override
    public void closeAccount(long accountNumber) {

    }
}

package com.sjprogramimng.bankapp.BankmanagementApp.Service;

import com.sjprogramimng.bankapp.BankmanagementApp.Entity.Account;

import java.util.List;

public interface AccountService {

    public Account createAccount(Account acccount);
    public Account getAccountDetailsByAccountNumber(long accountNumber);
    public List<Account> getAllAccountDetails();
    public Account depositAmount(long accountNumber, Double amount);
    public Account withdrawAmount(long accountNumber, Double amount);
    public void closeAccount(long accountNumber);

}

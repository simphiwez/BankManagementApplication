package com.sjprogramimng.bankapp.BankmanagementApp.Repo;

import com.sjprogramimng.bankapp.BankmanagementApp.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account , Long> {
}

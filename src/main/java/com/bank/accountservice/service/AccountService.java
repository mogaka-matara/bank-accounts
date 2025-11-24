package com.bank.accountservice.service;

import com.bank.accountservice.entity.Account;

import java.util.List;

public interface AccountService {
    Account createAccount(Account account);
    Account getAccount(Long id);
    Account deposit(Long id, Double amount);
    Account withdraw(Long id, Double amount);

    List<Account> getAllAccounts();
}

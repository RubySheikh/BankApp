package com.bankingapp.bankapp.service;

import java.util.List;

import com.bankingapp.bankapp.entity.Account;
import com.bankingapp.bankapp.entity.Transaction;

public interface BankService {

    String openAccount(String name, String email, String type);

    void deposit(String accountNumber, Double amount, String note);

    void withdraw(String accountNumber, Double amount, String note);

    void transfer(String fromAcc, String toAcc, Double amount, String note);

    List<Account> listAccounts();

    List<Transaction> getStatement(String accountNumber);

    List<Account> searchAccountsByCustomerName(String q);

}

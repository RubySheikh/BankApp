package com.bankingapp.bankapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bankingapp.bankapp.entity.Account;
import com.bankingapp.bankapp.entity.Transaction;
import com.bankingapp.bankapp.service.BankService;

import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/bank")   
@RequiredArgsConstructor
public class BankController {
private final BankService service;
   @PostMapping("/open")
    public String openAccount(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String type) {

        return service.openAccount(name, email, type);
    }
      @PostMapping("/deposit")
    public String deposit(
            @RequestParam String accountNumber,
            @RequestParam Double amount,
            @RequestParam(required = false) String note) {

        service.deposit(accountNumber, amount,
                note == null ? "Deposit" : note);
        return "Deposit successful";
    }
  @PostMapping("/withdraw")
    public String withdraw(
            @RequestParam String accountNumber,
            @RequestParam Double amount,
            @RequestParam(required = false) String note) {

        service.withdraw(accountNumber, amount,
                note == null ? "Withdraw" : note);
        return "Withdraw successful";
    }
@PostMapping("/transfer")
    public String transfer(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam Double amount,
            @RequestParam(required = false) String note) {

        service.transfer(from, to, amount,
                note == null ? "Transfer" : note);
        return "Transfer successful";
    }
@GetMapping("/accounts")
    public List<Account> listAccounts() {
        return service.listAccounts();
    }

 @GetMapping("/statement/{accountNumber}")
    public List<Transaction> statement(@PathVariable String accountNumber) {
        return service.getStatement(accountNumber);
    }
     @GetMapping("/search")
    public List<Account> search(@RequestParam String name) {
        return service.searchAccountsByCustomerName(name);
    }
}

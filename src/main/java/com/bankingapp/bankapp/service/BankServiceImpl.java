package com.bankingapp.bankapp.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bankingapp.bankapp.entity.Account;
import com.bankingapp.bankapp.entity.Customer;
import com.bankingapp.bankapp.entity.Transaction;
import com.bankingapp.bankapp.entity.Type;
import com.bankingapp.bankapp.repository.AccountRepository;
import com.bankingapp.bankapp.repository.CustomerRepository;
import com.bankingapp.bankapp.repository.TransactionRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
@Transactional
public class BankServiceImpl  implements BankService{
    private final AccountRepository accRepo;
    private final CustomerRepository customerRepo;
    private final TransactionRepository transRepo;
    private String getAccountNumber() {
    long count = accRepo.count() + 1;
    return String.format("AC%06d", count);
}

    @Override   
    public String openAccount(String name, String email, String type) {
        String customerId = UUID.randomUUID().toString();
        Customer customer = new Customer(customerId, name, email);
        customerRepo.save(customer);

        String accountNumber = getAccountNumber();

        Account account = new Account(
                accountNumber,
                customerId,
                0.0,
                type
        );

        accRepo.save(account);
        return accountNumber;
    }
    
    @Override
    public void deposit(String accountNumber, Double amount, String note) {
       Account account = accRepo.findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));

        account.setBalance(account.getBalance() + amount);

        Transaction tx = new Transaction(
                UUID.randomUUID().toString(),
                Type.DEPOSIT,
                accountNumber,
                amount,
                LocalDateTime.now(),
                note
        );

        transRepo.save(tx);
    }

    @Override
    public void withdraw(String accountNumber, Double amount, String note) {
        Account account = accRepo.findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);

        Transaction tx = new Transaction(
                UUID.randomUUID().toString(),
                Type.WITHDRAW,
                accountNumber,
                amount,
                LocalDateTime.now(),
                note
        );

        transRepo.save(tx);
    }

    @Override
    public void transfer(String fromAcc, String toAcc, Double amount, String note) {
        if (fromAcc.equals(toAcc)) {
            throw new RuntimeException("Cannot transfer to same account");
        }

        Account from = accRepo.findById(fromAcc)
                .orElseThrow(() -> new RuntimeException("From account not found"));

        Account to = accRepo.findById(toAcc)
                .orElseThrow(() -> new RuntimeException("To account not found"));

        if (from.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        Transaction outTx = new Transaction(
                UUID.randomUUID().toString(),
                Type.TRANSFER_OUT,
                fromAcc,
                amount,
                LocalDateTime.now(),
                note
        );

        Transaction inTx = new Transaction(
                UUID.randomUUID().toString(),
                Type.TRANSFER_IN,
                toAcc,
                amount,
                LocalDateTime.now(),
                note
        );

        transRepo.save(outTx);
        transRepo.save(inTx);
    }

    @Override
    public List<Account> listAccounts() {
       return accRepo.findAll()
                .stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());
    }

    @Override
    public List<Transaction> getStatement(String accountNumber) {
          return transRepo.findByAccountNumberOrderByTimestampAsc(accountNumber);
    }

    @Override
    public List<Account> searchAccountsByCustomerName(String q) {
         String query = (q == null) ? "" : q.toLowerCase();
        List<Account> result = new ArrayList<>();

        for (Customer c : customerRepo.findAll()) {
            if (c.getName().toLowerCase().contains(query)) {
                result.addAll(accRepo.findByCustomerId(c.getId()));
            }
        }

        result.sort(Comparator.comparing(Account::getAccountNumber));
        return result;
    }
    }



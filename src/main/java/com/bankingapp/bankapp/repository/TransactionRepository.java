package com.bankingapp.bankapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bankingapp.bankapp.entity.Transaction;


public interface TransactionRepository extends JpaRepository<Transaction, String> {
     List<Transaction> findByAccountNumberOrderByTimestampAsc(String accountNumber);

}

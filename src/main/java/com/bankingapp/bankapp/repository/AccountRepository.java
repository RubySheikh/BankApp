package com.bankingapp.bankapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bankingapp.bankapp.entity.Account;

public interface  AccountRepository extends JpaRepository<Account, String> {
   List<Account> findByCustomerId(String customerId);
}

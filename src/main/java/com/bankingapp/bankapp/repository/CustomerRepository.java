package com.bankingapp.bankapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bankingapp.bankapp.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String>{
    

}

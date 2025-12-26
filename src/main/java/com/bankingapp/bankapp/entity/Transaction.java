package com.bankingapp.bankapp.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
 @Id
    private String id;

    @Enumerated(EnumType.STRING)
    private Type type;

    private String accountNumber;

    private Double amount;

    private LocalDateTime timestamp;

    private String note;
}

package com.bank;

import com.bank.model.*;
import com.bank.repository.BankAccountRepository;
import com.bank.repository.CustomerRepository;
import com.bank.repository.TransactionRepository;

import javax.sound.midi.Soundbank;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;

public class Main {
    static void main(String[] args) {
        TransactionRepository transactionRepository = new TransactionRepository();

        // CREATE
        Transaction transaction = new Transaction(
                null,
                new BigDecimal("500.00"),
                TransactionType.DEPOSIT,
                "Test deposit"
        );

        transactionRepository.save(transaction, 5);

        System.out.println("Transaction saved!");

        // READ
        List<Transaction> transactions =
                transactionRepository.findByBankAccountId(5);

        for (Transaction item : transactions) {
            System.out.println(item);
        }
    }
    }


package com.bank.service;

import com.bank.model.AccountStatus;
import com.bank.model.BankAccount;
import com.bank.model.Transaction;

import java.math.BigDecimal;
import java.util.List;

public class BankAccountService {

    void deposit(BankAccount bankAccount, BigDecimal amount) {
        bankAccount.deposit(amount);
    }

    void withdraw(BankAccount bankAccount, BigDecimal amount) {
        bankAccount.withdraw(amount);
    }

    BigDecimal getBalance(BankAccount bankAccount) {
        return bankAccount.getBalance();
    }

    List<Transaction> getTransactions(BankAccount bankAccount) {
       return bankAccount.getTransactions();
    }

    void blockAccount(BankAccount bankAccount) {
        if(bankAccount.getStatus() == AccountStatus.CLOSED) {
            throw new IllegalStateException("Account closed");
        }
            bankAccount.setStatus(AccountStatus.BLOCKED);

    }

    void unblockAccount(BankAccount bankAccount) {
        if (bankAccount.getStatus() == AccountStatus.CLOSED) {
            throw new IllegalStateException("Account closed");
        }
        bankAccount.setStatus(AccountStatus.ACTIVE);
    }

    void closeAccount(BankAccount bankAccount) {
        bankAccount.setStatus(AccountStatus.CLOSED);
    }

}

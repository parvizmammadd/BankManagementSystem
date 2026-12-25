package com.bank.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {
    //Fields
    private String accountNumber;
    private BigDecimal balance;
    private Customer owner;

    private List<Transaction> transactions = new ArrayList<>();

    private static long transactionCounter = 0;

    private AccountStatus status;


    //Parameterized Constructor
    public BankAccount(String accountNumber, BigDecimal balance, Customer owner) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.owner = owner;
        this.status = AccountStatus.ACTIVE;
    }


    //Getters


    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }

    public AccountStatus getStatus() {return status;}

    public void setStatus(AccountStatus status) {this.status = status;}

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", owner=" + owner +
                ", status=" + status +
                '}';
    }


    //Bu metod məbləği yoxlayır
    private void validateDepositAmount(BigDecimal amount) {
        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount cannot be negative");
        }
    }

    //Bu metod hesabın aktivliyini yoxlayır
    private void validateAccountStatus() {
        if(status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("Account status is not ACTIVE");
        }
    }

    //Bu metod məbləğin balansdan böyük olub-olmadığını yoxlayır
    private void validateSufficientBalance(BigDecimal amount) {
        if (balance.compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient balance");
        }
    }

    public void deposit(BigDecimal amount) {

        validateDepositAmount(amount);
        validateAccountStatus();

        balance = balance.add(amount);
        transactionCounter++;
        Transaction transaction = new Transaction(
                transactionCounter, amount, TransactionType.DEPOSIT, "Money Deposited"
        );
        addTransaction(transaction);
    }

    public void withdraw(BigDecimal amount) {

        validateDepositAmount(amount);
        validateAccountStatus();
        validateSufficientBalance(amount);

            balance = balance.subtract(amount);
            transactionCounter++;
            Transaction transaction = new Transaction(
                    transactionCounter, amount, TransactionType.WITHDRAW, "Money withdraw");
            addTransaction(transaction);

    }

    //transaction
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

}

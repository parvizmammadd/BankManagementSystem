package com.bank.service;

import com.bank.model.AccountStatus;
import com.bank.model.BankAccount;
import com.bank.model.Customer;
import com.bank.model.Transaction;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountServiceTest {


    private Customer customer;
    private BankAccount bankAccount;
    private BankAccountService bankAccountService;



    @BeforeEach
    void setUp() {
        customer = new Customer("Parviz", "Mammadov","parviz@gmail.com");
        bankAccount = new BankAccount("12345", BigDecimal.valueOf(100), customer);
        bankAccountService = new BankAccountService();

    }

    @Test
    void depositShouldIncreaseBalance() {
        bankAccountService.deposit(bankAccount,  BigDecimal.valueOf(50));
        assertEquals(BigDecimal.valueOf(150), bankAccountService.getBalance(bankAccount));
    }

    @Test
    void withdrawShouldDecreaseBalance() {
        bankAccountService.withdraw(bankAccount,  BigDecimal.valueOf(50));
        assertEquals(BigDecimal.valueOf(50), bankAccountService.getBalance(bankAccount));
    }

    @Test
    void depositShouldThrowExceptionForNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> bankAccountService.deposit(bankAccount,  BigDecimal.valueOf(-50)));
    }

    @Test
    void withdrawShouldThrowExceptionForInsufficientBalance() {
        assertThrows(IllegalStateException.class,
                () -> bankAccountService.withdraw(bankAccount,  BigDecimal.valueOf(200)));
    }

    @Test
    void getTransactionsShouldReturnTransactionHistory() {
        bankAccountService.deposit(bankAccount, BigDecimal.valueOf(50));
        bankAccountService.withdraw(bankAccount, BigDecimal.valueOf(20));
        List<Transaction> transactions =
                bankAccountService.getTransactions(bankAccount);
        assertEquals(2, transactions.size());
    }

    @Test
    void blockAccountShouldChangeStatusToBlocked() {
        bankAccountService.blockAccount(bankAccount);
        assertEquals(AccountStatus.BLOCKED, bankAccount.getStatus());
    }

    @Test
    void unblockAccountShouldChangeStatusToActive() {
        bankAccountService.blockAccount(bankAccount);
        bankAccountService.unblockAccount(bankAccount);
        assertEquals(AccountStatus.ACTIVE, bankAccount.getStatus());
    }

    @Test
    void closedAccountShouldChangeStatusToClosed() {
        bankAccountService.closeAccount(bankAccount);
        assertEquals(AccountStatus.CLOSED, bankAccount.getStatus());
    }

    @Test
    void unblockAccountShouldThrowExceptionForClosedAccount() {
        bankAccountService.closeAccount(bankAccount);
        assertThrows(IllegalStateException.class,
                () -> bankAccountService.unblockAccount(bankAccount));
        assertEquals(AccountStatus.CLOSED, bankAccount.getStatus());
    }

    @Test
    void blockAccountShouldThrowExceptionForClosedAccount() {
        bankAccountService.closeAccount(bankAccount);
        assertThrows(IllegalStateException.class,
                () -> bankAccountService.blockAccount(bankAccount));
        assertEquals(AccountStatus.CLOSED, bankAccount.getStatus());
    }


    @AfterEach
    void tearDown() {
        System.out.println("Test completed");
    }

    @BeforeAll
    static void beforeAll() {
        System.out.println("All tests starting");
    }
    @AfterAll
    static void afterAll() {
        System.out.println("All tests finished");
    }
}

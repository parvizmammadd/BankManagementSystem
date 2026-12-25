package com.bank.model;

import org.junit.jupiter.api.*;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {

    //Fields for beforeEach

    private Customer customer;
    private BankAccount bankAccount;

    //BeforeEach

    @BeforeEach
    void setUp() {
        customer = new Customer("Parviz", "Mammadov", "parviz@gmail.com");
        bankAccount = new BankAccount("12345", BigDecimal.valueOf(100), customer);
    }

    //Deposit test
    @Test
    void depositShouldIncreaseBalance() {
        bankAccount.deposit(BigDecimal.valueOf(50));
        assertEquals(BigDecimal.valueOf(150),bankAccount.getBalance());
    }

    //Withdraw test
    @Test
    void withdrawShouldDecreaseBalance() {
        bankAccount.withdraw(BigDecimal.valueOf(50));
        assertEquals(BigDecimal.valueOf(50),bankAccount.getBalance());
    }

    //Negative amount deposit test
    @Test
    void depositShouldThrowExceptionForNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            bankAccount.deposit(BigDecimal.valueOf(-50));
        });
    }

    //Very amount withdraw test
    @Test
    void withdrawShouldThrowExceptionForInsufficientBalance() {
        assertThrows(IllegalStateException.class, () -> {
            bankAccount.withdraw(BigDecimal.valueOf(150));
        });
    }

    //Account is Blocked deposit Test
    @Test
    void depositShouldThrowExceptionWhenAccountIsBlocked() {
        assertThrows(IllegalStateException.class, () -> {
            bankAccount.setStatus(AccountStatus.BLOCKED);
            bankAccount.deposit(BigDecimal.valueOf(50));
        });
    }

    //Account is Blocked withdraw test
    @Test
    void withdrawShouldThrowExceptionWhenAccountIsBlocked() {
        assertThrows(IllegalStateException.class, () -> {
            bankAccount.setStatus(AccountStatus.BLOCKED);
            bankAccount.withdraw(BigDecimal.valueOf(50));
        });
    }


    //AfterEach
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

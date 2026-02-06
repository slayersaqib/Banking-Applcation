package test;

import org.example.BankApplication;
import org.example.Enums.AccountType;
import org.example.enitity.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CheckingAccountTest {

    private BankApplication bankApp;

    @BeforeEach
    void setup() {
        bankApp = new BankApplication();
    }

    @Test
    void openAccount_shouldCreateCheckingAccount() {
        Account acc = bankApp.openAccount("Aman", AccountType.CHECKING, 500);

        assertNotNull(acc);
        assertEquals(500, acc.getBalance());
    }

    @Test
    void openAccount_shouldCreateSavingsAccount() {
        Account acc = bankApp.openAccount("Amit", AccountType.SAVINGS, 1000);

        assertNotNull(acc);
        assertEquals(1000, acc.getBalance());
    }

    @Test
    void closeAccount_shouldFail_ifAccountDoesNotExist() {
        String result = bankApp.closeAccount("9999");

        assertEquals("Invalid Account number", result);
    }

    @Test
    void closeAccount_shouldFail_ifBalanceIsNotZero() {
        Account acc = bankApp.openAccount("Sumit", AccountType.CHECKING, 500);

        String result = bankApp.closeAccount(acc.getAccountNumber());

        assertEquals("Can not closed the account, Balance is still in the account", result);
    }

    @Test
    void closeAccount_shouldSucceed_ifBalanceIsZero() {
        Account acc = bankApp.openAccount("pal", AccountType.CHECKING, 0);

        String result = bankApp.closeAccount(acc.getAccountNumber());

        assertEquals("Account removed Successfully", result);
    }
}


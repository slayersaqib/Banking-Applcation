package test;

import org.example.Enums.TransactionStatus;
import org.example.enitity.CheckingAccount;
import org.example.enitity.Transaction;
import org.example.enitity.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionServiceTest {

    private TransactionService transactionService;
    private CheckingAccount account;

    @BeforeEach
    void setup() {
        transactionService = new TransactionService();
        account = new CheckingAccount("1234", "Aman", 1000);
    }

    @Test
    void depositShouldIncreaseBalance() {
        Transaction tx = transactionService.executeDeposit(account, 200);

        assertEquals(TransactionStatus.SUCCESS, tx.getStatus());
        assertEquals(1200, account.getBalance());
    }

    @Test
    void withdrawShouldDecreaseBalance() {
        Transaction tx = transactionService.executeWithdraw(account, 300);

        assertEquals(TransactionStatus.SUCCESS, tx.getStatus());
        assertEquals(700, account.getBalance());
    }

    @Test
    void withdrawShouldFailIfInsufficientBalance() {
        Transaction tx = transactionService.executeWithdraw(account, 2000);

        assertEquals(TransactionStatus.FAILED, tx.getStatus());
        assertEquals(1000, account.getBalance());
    }

}


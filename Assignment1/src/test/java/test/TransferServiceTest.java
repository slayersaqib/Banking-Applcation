package test;

import org.example.Enums.TransactionStatus;
import org.example.enitity.CheckingAccount;
import org.example.enitity.Transaction;
import org.example.enitity.TransactionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransferServiceTest {
    private TransactionService transactionService;
    private CheckingAccount fromAccount;
    private CheckingAccount toAccount;

    @BeforeEach
    void setup() {
        transactionService = new TransactionService();
        fromAccount = new CheckingAccount("A1", "Aman", 1000);
        toAccount = new CheckingAccount("A2", "Rohit", 500);
    }

    @Test
    void transferShouldDecreaseFromAccountAndIncreaseToAccount() {
        // withdraw
        Transaction withdrawTx = transactionService.executeWithdraw(fromAccount, 200);
        assertEquals(TransactionStatus.SUCCESS, withdrawTx.getStatus());

        // deposit
        Transaction depositTx = transactionService.executeDeposit(toAccount, 200);
        assertEquals(TransactionStatus.SUCCESS, depositTx.getStatus());

        assertEquals(800, fromAccount.getBalance());
        assertEquals(700, toAccount.getBalance());
    }

    @Test
    void transferShouldFailIfWithdrawFails() {
        // withdraw more than balance
        Transaction withdrawTx = transactionService.executeWithdraw(fromAccount, 2000);

        assertEquals(TransactionStatus.FAILED, withdrawTx.getStatus());
        assertEquals(1000, fromAccount.getBalance());

        // deposit must NOT happen
        assertEquals(500, toAccount.getBalance());
    }

    @Test
    void transferShouldHandleMultipleTransfers() {
        transactionService.executeWithdraw(fromAccount, 100);
        transactionService.executeDeposit(toAccount, 100);

        transactionService.executeWithdraw(fromAccount, 200);
        transactionService.executeDeposit(toAccount, 200);

        assertEquals(700, fromAccount.getBalance());
        assertEquals(800, toAccount.getBalance());
    }

    @Test
    void transferShouldNotChangeBalanceWhenAmountIsZero() {
        Transaction withdrawTx = transactionService.executeWithdraw(fromAccount, 0);
        System.out.println(withdrawTx.getStatus());
        assertEquals(TransactionStatus.FAILED, withdrawTx.getStatus());
        assertEquals(1000, fromAccount.getBalance());
        assertEquals(500, toAccount.getBalance());
    }
}

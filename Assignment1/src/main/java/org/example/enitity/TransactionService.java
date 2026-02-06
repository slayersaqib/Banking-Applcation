package org.example.enitity;

import org.example.Factory.AccountManagerFactory;
import org.example.Strategy.AccountManager;

public class TransactionService {

    public Transaction executeDeposit(Account account, double amount) {
        AccountManager manager = AccountManagerFactory.getManager(account.getAccountType());

        Transaction tx = manager.deposit(account, amount);
        account.addTransaction(tx, manager);
        return tx;
    }

    public Transaction executeWithdraw(Account account, double amount) {
        AccountManager manager =
                AccountManagerFactory.getManager(account.getAccountType());

        Transaction tx = manager.withdraw(account, amount);
        account.addTransaction(tx, manager);
        return tx;
    }

    public void applyMonthlyInterest(Account account) {
        AccountManager manager = AccountManagerFactory.getManager(account.getAccountType());
        manager.applyMonthlyInterest(account);
    }
}

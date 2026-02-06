package org.example.Strategy;

import org.example.enitity.Account;
import org.example.enitity.Transaction;

public interface AccountManager {


    Transaction deposit(Account account, double amount);

    Transaction withdraw(Account account, double amount);

    String applyMonthlyInterest(Account account);

}

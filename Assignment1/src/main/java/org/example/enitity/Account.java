package org.example.enitity;

import org.example.Enums.AccountType;
import org.example.Enums.TransactionStatus;
import org.example.Enums.TransactionType;
import org.example.Strategy.AccountManager;
import org.example.Strategy.CheckingAccountManager;
import org.example.Strategy.SavingAccountManager;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Account {

    private final String accountNumber;
    protected String customerName;
    private double balance;

    // month -> successful transaction count
    protected final Map<YearMonth, Integer> monthlyTransactionCount =
            new HashMap<>();

    // complete transaction history
    protected final List<Transaction> transactionHistory =
            new ArrayList<>();

    protected Account(String accountNumber,
                      String customerName,
                      double initialBalance) {

        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = initialBalance;
    }

    // ---------- Getters ----------

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    // ---------- Controlled Balance Updates ----------

    public void credit(double amount) {
        this.balance += amount;
    }

    public void debit(double amount) {
        this.balance -= amount;
    }

    // ---------- Transaction Tracking ----------

    public Transaction addTransaction(Transaction transaction, AccountManager accManager) {
        transactionHistory.add(transaction);
        if (transaction.getStatus() == TransactionStatus.SUCCESS) {
            if(accManager instanceof CheckingAccountManager ||
                    (accManager instanceof SavingAccountManager && transaction.getType() == TransactionType.WITHDRAWAL)) {
                YearMonth month = YearMonth.from(transaction.getTimestamp());
                monthlyTransactionCount.merge(month, 1, Integer::sum);
            }
        }

        return transaction;
    }

    public int getTransactionsThisMonth() {
        return monthlyTransactionCount.getOrDefault(YearMonth.now(), 0);
    }

    public List<Transaction> getTransactionHistory() {
        return List.copyOf(transactionHistory);
    }

    // ---------- Abstract Method ----------

    public abstract AccountType getAccountType();
}

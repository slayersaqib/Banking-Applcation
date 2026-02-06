package org.example.enitity;

import org.example.Enums.AccountType;

import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

public class SavingsAccount extends Account{

    public static final double MINIMUM_BALANCE = 100.0;
    public static final int MAX_WITHDRAWALS_PER_MONTH = 5;
    public static final double MONTHLY_INTEREST_RATE = 0.02;

    // Month -> withdrawal count
    private final Map<YearMonth, Integer> monthlyWithdrawalCount =
            new HashMap<>();

    public SavingsAccount(String accountNumber,
                          String customerName,
                          double initialBalance) {
        super(accountNumber, customerName, initialBalance);
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.SAVINGS;
    }

    /**
     * Number of withdrawals in the current month.
     */
    public int getWithdrawalsThisMonth() {
        return monthlyWithdrawalCount.getOrDefault(
                YearMonth.now(), 0
        );
    }

    /**
     * Checks whether withdrawal is allowed based on
     * minimum balance and monthly withdrawal limit.
     */
    public boolean canWithdraw(double amount) {
        double currentBalance = getBalance();

        return (currentBalance - amount) >= MINIMUM_BALANCE &&
                getWithdrawalsThisMonth() < MAX_WITHDRAWALS_PER_MONTH;
    }

    /**
     * Records a successful withdrawal for the current month.
     */
    public void recordWithdrawal() {
        monthlyWithdrawalCount.merge(
                YearMonth.now(), 1, Integer::sum
        );
    }

    /**
     * Applies monthly interest to the balance.
     */
    public void applyMonthlyInterest() {
        double interest = getBalance() * MONTHLY_INTEREST_RATE;
        credit(interest);
    }


}

package org.example.Strategy;

import org.example.Enums.TransactionStatus;
import org.example.Enums.TransactionType;
import org.example.enitity.SavingsAccount;
import org.example.enitity.Transaction;
import org.example.enitity.Account;

public class SavingAccountManager implements AccountManager{

    @Override
    public synchronized Transaction deposit(Account account, double amount) {
        double before = account.getBalance();

        account.credit(amount);

        return new Transaction(
                TransactionType.DEPOSIT, amount, before, account.getBalance(), TransactionStatus.SUCCESS, "Deposit Successful"
        );
    }

    @Override
    public synchronized Transaction withdraw(Account account, double amount) {
        SavingsAccount savingsAccount = (SavingsAccount) account;
        double before = savingsAccount.getBalance();
        int transactionThisMonth = savingsAccount.getWithdrawalsThisMonth();

        if(amount == 0.0){
            return new Transaction(TransactionType.WITHDRAWAL, amount, before, before, TransactionStatus.FAILED, "Zero Amount cannot be withdraw");
        }

        if (!savingsAccount.canWithdraw(amount)) {
            String reason = savingsAccount.getWithdrawalsThisMonth() >= SavingsAccount.MAX_WITHDRAWALS_PER_MONTH ?
                            "Maximum monthly withdrawals exceeded"
                            : "Minimum balance of $100 must be maintained";
            return new Transaction(TransactionType.WITHDRAWAL, amount, before, before, TransactionStatus.FAILED, reason);
        }

        savingsAccount.debit(amount);
        savingsAccount.recordWithdrawal();

        return new Transaction(
                TransactionType.WITHDRAWAL, amount, before, savingsAccount.getBalance(), TransactionStatus.SUCCESS, "Withdrawal Successful"
        );
    }

    public String applyMonthlyInterest(Account account) {
        SavingsAccount savingsAccount = (SavingsAccount) account;
        savingsAccount.applyMonthlyInterest();
        return "Interest has been Credited";
    }
}

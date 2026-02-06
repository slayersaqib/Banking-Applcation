package org.example.Strategy;

import org.example.Enums.TransactionStatus;
import org.example.Enums.TransactionType;
import org.example.enitity.CheckingAccount;
import org.example.enitity.Transaction;
import org.example.enitity.Account;


public class CheckingAccountManager implements AccountManager{

    @Override
    public synchronized Transaction deposit(Account account, double amount) {
        CheckingAccount checkingAccount = (CheckingAccount) account;

        double before = account.getBalance();
        double fee = checkingAccount.getTransactionFee();
        double totalCreditAmount = amount - fee;

        account.credit(totalCreditAmount);

        return new Transaction(TransactionType.DEPOSIT, amount, before, account.getBalance(), TransactionStatus.SUCCESS, "Deposit Successfull"
        );
    }

    @Override
    public synchronized Transaction withdraw(Account account, double amount) {
        CheckingAccount checkingAccount = (CheckingAccount) account;

        double before = checkingAccount.getBalance();
        double fee = checkingAccount.getTransactionFee();
        double totalDebit = amount + fee;

        if (before < totalDebit || (amount == 0.0) ) {
            return new Transaction(
                    TransactionType.WITHDRAWAL,
                    amount,
                    before,
                    before,
                    TransactionStatus.FAILED,
                    "Insufficient balance including transaction fee"
            );
        }

        checkingAccount.debit(totalDebit);

        return new Transaction(
                TransactionType.WITHDRAWAL,
                amount,
                before,
                checkingAccount.getBalance(),
                TransactionStatus.SUCCESS,
                "WithDrawl Successful"
        );
    }

    public String applyMonthlyInterest(Account account){
        return "Interest is not applicable for this account";
    }

}

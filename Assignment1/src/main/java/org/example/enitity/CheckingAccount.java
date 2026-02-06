package org.example.enitity;

import org.example.Enums.AccountType;

public class CheckingAccount extends Account{

    public static final int FREE_TRANSACTIONS_PER_MONTH = 10;
    public static final double TRANSACTION_FEE = 2.50;

    public CheckingAccount(String accountNumber,
                           String customerName,
                           double initialBalance) {
        super(accountNumber, customerName, initialBalance);
    }

    @Override
    public AccountType getAccountType() {
        return AccountType.CHECKING;
    }

    /**
     * Returns true if transaction fee should be applied
     * for the current month.
     */
    public boolean isTransactionFeeApplicable() {
        return getTransactionsThisMonth() >= FREE_TRANSACTIONS_PER_MONTH;
    }

    /**
     * Returns the transaction fee for the current transaction.
     */
    public double getTransactionFee() {
        return isTransactionFeeApplicable() ? TRANSACTION_FEE : 0.0;
    }
}

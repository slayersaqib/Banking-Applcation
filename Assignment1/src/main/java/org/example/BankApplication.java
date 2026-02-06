package org.example;

import org.example.Enums.AccountType;
import org.example.Enums.TransactionStatus;
import org.example.enitity.Account;
import org.example.enitity.CheckingAccount;
import org.example.enitity.SavingsAccount;
import org.example.enitity.Transaction;
import org.example.enitity.TransactionService;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;


public class BankApplication {
    private final Map<String, Account> accounts = new HashMap<>();
    private final TransactionService transactionService = new TransactionService();

    // ---------- ACCOUNT LIFECYCLE ----------

    public Account openAccount(String customerName, AccountType type, double intialAmount) {

        long min = 10000000L;
        long max = 99999999L;
        String accNo = "" + ThreadLocalRandom.current().nextLong(min, max+1);

        // String accNo = UUID.randomUUID().toString().substring(0,8);

        Account account = switch (type) {
            case CHECKING -> new CheckingAccount(accNo, customerName, intialAmount);
            case SAVINGS -> new SavingsAccount(accNo, customerName, intialAmount);
        };

        accounts.put(accNo, account);

        return account;
    }

    public String closeAccount(String accNo) {
        if(!verifyAccount(accNo)){
            return "Invalid Account number";
        }

        Account account = getAccount(accNo);
        if (account.getBalance() != 0) {
            return "Can not closed the account, Balance is still in the account";
        }

        accounts.remove(accNo);
        return "Account removed Successfully";
    }

    // ---------- TRANSACTIONS ----------
    // Deposit in an account with specific amount
    public Transaction deposit(String accNo, double amount) {
        if(!verifyAccount(accNo)) {
            Transaction failedTx = Transaction.getFailedTransaction();
            failedTx.setReason("invalid account number");
            return failedTx;
        }
        return transactionService.executeDeposit(getAccount(accNo), amount);
    }

    // Withdraw from an account with specific amount
    public Transaction withdraw(String accNo, double amount) {
        if(!verifyAccount(accNo)) {
            Transaction failedTx = Transaction.getFailedTransaction();
            failedTx.setReason("invalid account number");
            return failedTx;
        }
        return transactionService.executeWithdraw( getAccount(accNo), amount);
    }

    // Transfer from one account to the other account
    public Transaction transfer(String fromAcc, String toAcc, double amount) {

        if(!verifyAccount(fromAcc) || !verifyAccount(toAcc)){
            Transaction failedTx = Transaction.getFailedTransaction();
            failedTx.setReason("invalid account number");
            return failedTx;
        }
        if(fromAcc.equals(toAcc)){
            Transaction failedTx = Transaction.getFailedTransaction();
            failedTx.setReason("Same account number for both withdrawer and depositor");
        }

        Account fromAccount = getAccount(fromAcc);
        Account toAccount = getAccount(toAcc);

        Transaction withdrawTx = transactionService.executeWithdraw(fromAccount, amount);

        if (withdrawTx.getStatus() == TransactionStatus.FAILED) {
            return withdrawTx;
        }

        Transaction depositTx = transactionService.executeDeposit(toAccount, amount);

        return depositTx;
    }

    // ---------- REPORTING ----------

    public List<Transaction> getTransactionHistory(String accNo, LocalDate start, LocalDate end) {

        return getAccount(accNo).getTransactionHistory().stream()
                .filter(tx -> {
                    LocalDate d = tx.getTimestamp().toLocalDate();
                    return !d.isBefore(start) && !d.isAfter(end);
                }).toList();
    }

    // ---------- MONTHLY PROCESSING ----------
    public void applyMonthlyInterest() {
        accounts.values().forEach(transactionService::applyMonthlyInterest);
    }

    // ---------- HELPER ----------
    private Account getAccount(String accNo) {
        Account account = accounts.get(accNo);
        return account;
    }

    public boolean verifyAccount(String accNo){
        Account acc = getAccount(accNo);
        if(acc == null) return false;
        return true;
    }

    public void prinBankAcc(){
        for(Map.Entry<String, Account> mp : accounts.entrySet()){
            System.out.println(mp.getKey());
        }
    }
}

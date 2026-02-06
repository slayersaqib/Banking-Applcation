package org.example;

import org.example.Enums.AccountType;
import org.example.enitity.Account;
import org.example.enitity.Transaction;

import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class BankMainDemo {
    public static void main(String[] args) {

        System.out.println("===== BANK APPLICATION START =====");

        BankApplication bank = new BankApplication();
        Account acc1 = bank.openAccount("Aman", AccountType.CHECKING, 1000);

        Account acc2 = bank.openAccount("Puneeth", AccountType.CHECKING, 300);

        Account acc3 = bank.openAccount("Akram  ", AccountType.SAVINGS, 500);

        Account acc4 = bank.openAccount("Rakesh", AccountType.SAVINGS, 150);

        // ---------- Perform Transactions ----------
        Transaction tx1 = bank.deposit(acc1.getAccountNumber(), 200);
        System.out.println("Transaction1 got " + tx1.getStatus() + " " + tx1.getReason()); // successful total amount in Aman will be 1200

        Transaction tx2 = bank.withdraw(acc1.getAccountNumber(), 100);
        System.out.println("Transaction2 got " + tx2.getStatus() + " " + tx2.getReason()); // successful total amount in Aman will be 1100

        Transaction tx3 = bank.withdraw(acc3.getAccountNumber(), 50);
        System.out.println("Transaction3 got " + tx3.getStatus() + " " + tx3.getReason()); // successful total amount in Sumit will be 450

        Transaction tx4 = bank.withdraw(acc3.getAccountNumber(), 50);
        System.out.println("Transaction4 got " + tx4.getStatus() + " " + tx4.getReason());  // successful total amount in Sumit will be 400

        Transaction tx5 = bank.withdraw(acc3.getAccountNumber(), 50);
        System.out.println("Transaction5 got " + tx5.getStatus() + " " + tx5.getReason());  // successful total amount in Sumit will be 350

        Transaction tx6 = bank.withdraw(acc3.getAccountNumber(), 50);
        System.out.println("Transaction8 got " + tx6.getStatus() + " " + tx6.getReason()); // successful total amount in Sumit will be 300

        Transaction tx7 = bank.withdraw(acc3.getAccountNumber(), 50);
        System.out.println("Transaction7 got " + tx7.getStatus() + " " + tx7.getReason()); // successful total amount in Sumit will be 250

        Transaction tx8 = bank.withdraw(acc3.getAccountNumber(), 50);
        System.out.println("Transaction8 got " + tx8.getStatus() + " " + tx8.getReason());  //  Failed exceeds limit for Sumit Saving Accounts

        Transaction tx9 = bank.withdraw(acc4.getAccountNumber(), 100);
        System.out.println("Transaction9 got " + tx9.getStatus() + " " + tx9.getReason()); //  Failed Minimum balance is required in saving account

        Transaction tx10 = bank.transfer(acc1.getAccountNumber(), acc2.getAccountNumber(), 300); // Success Aman balance 800, Amit balance 600
        System.out.println("Transaction10 got " + tx10.getStatus() + " " + tx10.getReason());

        Transaction tx11= bank.transfer(acc2.getAccountNumber(), acc3.getAccountNumber(), 1000);
        System.out.println("Transaction11 got " + tx11.getStatus() + " " + tx11.getReason());  // insufficient funds in Amit account

        Transaction tx12= bank.transfer(acc2.getAccountNumber(), acc2.getAccountNumber(), 1000);
        System.out.println("Transaction12 got " + tx12.getStatus() + " " + tx12.getReason()); // same Account number for Transfer

        Transaction tx13= bank.transfer(acc2.getAccountNumber(), "abc", 1000);
        System.out.println("Transaction13 got " + tx13.getStatus() + " " + tx13.getReason()); // invalid account number

        Transaction tx14 = bank.withdraw(acc1.getAccountNumber(), 10);
        System.out.println("Transaction14 got " + tx14.getStatus() + " " + tx14.getReason());// successful total amount in Aman will be 790

        Transaction tx15 = bank.withdraw(acc1.getAccountNumber(), 10);
        System.out.println("Transaction15 got " + tx15.getStatus() + " " + tx15.getReason()); // successful total amount in Aman will be 780

        Transaction tx16 = bank.withdraw(acc1.getAccountNumber(), 10);
        System.out.println("Transaction16 got " + tx16.getStatus() + " " + tx16.getReason()); // successful total amount in Aman will be 770

        Transaction tx17 = bank.withdraw(acc1.getAccountNumber(), 10);
        System.out.println("Transaction17 got " + tx17.getStatus() + " " + tx17.getReason()); // successful total amount in Aman will be 760

        Transaction tx18 = bank.withdraw(acc1.getAccountNumber(), 10);
        System.out.println("Transaction18 got " + tx18.getStatus() + " " + tx18.getReason()); // successful total amount in Aman will be 750

        Transaction tx19 = bank.withdraw(acc1.getAccountNumber(), 10);
        System.out.println("Transaction19 got " + tx19.getStatus() + " " + tx19.getReason()); // successful total amount in Aman will be 740

        Transaction tx20 = bank.withdraw(acc1.getAccountNumber(), 10);
        System.out.println("Transaction20 got " + tx20.getStatus() + " " + tx20.getReason()); // successful total amount in Aman will be 730

        Transaction tx21 = bank.withdraw(acc1.getAccountNumber(), 10);
        System.out.println("Transaction21 got " + tx21.getStatus() + " " + tx21.getReason()); // successful total amount in Aman will be 1017.5, charged transactionFees



        // ---------- Apply Monthly Interest ----------
        ScheduledExecutorService sch = Executors.newSingleThreadScheduledExecutor();

        long initialDelay = 0;
        long period = 30;

        sch.scheduleAtFixedRate(
                () -> bank.applyMonthlyInterest(),
                initialDelay,
                period,
                TimeUnit.DAYS
        );

        // ---------- Print Statements ----------
        printStatement(bank, acc1);
        printStatement(bank, acc2);
        printStatement(bank, acc3);
        printStatement(bank, acc4);

        System.out.println("===== BANK APPLICATION END =====");
    }

    private static void printStatement(BankApplication bank, Account account) {

        System.out.println("\n--------------------------------");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Customer Name  : " + account.getCustomerName());
        System.out.println("Final Balance  : " + account.getBalance());
        System.out.println("Transactions:");

        List<Transaction> transactions = bank.getTransactionHistory(account.getAccountNumber(),
                LocalDate.now().minusMonths(1), LocalDate.now().plusDays(1));

        for (Transaction tx : transactions) {
            System.out.println( tx.getTimestamp() + " | " +
                            tx.getType() + " | " +
                            tx.getAmount() + " | " +
                            tx.getStatus() +
                            (tx.getReason() != null ? " (" + tx.getReason() + ")" : "")
            );
        }
        System.out.println("--------------------------------");
    }

}
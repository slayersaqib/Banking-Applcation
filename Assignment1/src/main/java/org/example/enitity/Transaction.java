package org.example.enitity;

import java.time.LocalDateTime;
import java.util.UUID;

import org.example.Enums.TransactionStatus;
import org.example.Enums.TransactionType;

public class Transaction {

    private final String transactionId;
    private final LocalDateTime timestamp;
    private final TransactionType type;
    private final double amount;
    private final double balanceBefore;
    private final double balanceAfter;
    private final TransactionStatus status;
    private String reason;

    public Transaction(TransactionType type, double amount, double balanceBefore,
                       double balanceAfter, TransactionStatus status, String reason) {

        this.transactionId = UUID.randomUUID().toString();
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceBefore = balanceBefore;
        this.balanceAfter = balanceAfter;
        this.status = status;
        this.reason = reason;
    }
    public String getTransactionId() {
        return transactionId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceBefore() {
        return balanceBefore;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String stReason){
        reason = stReason;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + transactionId + '\'' +
                ", timestamp=" + timestamp +
                ", type=" + type +
                ", amount=" + amount +
                ", balanceBefore=" + balanceBefore +
                ", balanceAfter=" + balanceAfter +
                ", status=" + status +
                (reason != null ? ", reason='" + reason + '\'' : "") +
                '}';
    }

    public static Transaction getFailedTransaction(){
        return new Transaction(TransactionType.WITHDRAWAL, 0 ,0 ,0, TransactionStatus.FAILED,"Failed");
    }
}


package BMS;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Transaction implements Serializable {

    private static final long serialVersionUID =1L;
    
    private final int transactionId; 
    private final int accountNumber;
    private final String transactionType;
    private final int amount;
    private final int balanceAfterTransaction; 
    private final LocalDate date;
    private final LocalTime time;

    public Transaction(int transactionId, int accountNumber, String transactionType, 
                       int amount, int balanceAfterTransaction, LocalDate date, LocalTime time) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.date = date;
        this.time = time;
    }

    public int getTransactionId() {
    return transactionId;
}

    @Override
    public String toString() {
        return String.format(
            "%n%nTransaction Id : %d%nAccount Number : %d%nTransaction Type : %s%nAmount : %d%nBalance After : %d%nDate : %s%nTime : %s",
            transactionId, accountNumber, transactionType, amount, balanceAfterTransaction, date, time
        );
    }
}

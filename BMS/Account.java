package BMS;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import BMS.Exceptions.InsufficientBalanceException;

public class Account implements BankOperations,Serializable {

    private static final long serialVersionUID = 1L;
    private String name;
    private final int CustomerId;
    private String DOB;
    private long phno;
    private final int AccountNo;
    private int PIN;
    protected int balance;
    private String accountType;

    private ArrayList<Transaction> transactions = new ArrayList<>();
    private static int nextTransactionId=56789;

    public Account(String name,int CustomerId, String DOB, long phno, int AcccountNo, int PIN, String accountType, int balance) {
        this.name= name;
        this.CustomerId=CustomerId;
        this.DOB=DOB;
        this.phno= phno;
        this.AccountNo= AcccountNo;
        this.PIN=PIN;
        this.accountType= accountType;
        this.balance=balance;   
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getCusId(){
        return this.CustomerId;
    }

    public int getAcNo(){
        return this.AccountNo;
    }

    public String getDOB(){
        return this.DOB;
    }

    public void setDOB(String DOB){
        this.DOB=DOB;
    }

    public long getphno(){
        return this.phno;
    }

    public void setPhno(long phno){
        this.phno=phno;
    }

    public int getPIN(){
        return this.PIN;
    }

    public void setPIN(int PIN){
        this.PIN = PIN;
    }

    public int getBalance(){
        return this.balance;
    }

    public String getAccountType(){
        return this.accountType;
    }

    public void setAccountType(String accountType){
        this.accountType= accountType;
    }

    public static int getTransactionId(){
        return nextTransactionId++;
    }

    public static int getNextTransactionId() {
    return nextTransactionId;
}

public static void setNextTransactionId(int id) {
    nextTransactionId = id;
}
    
    @Override
    public String toString() {
        return String.format("%n%nAccount Number: %d%nCustomerID: %d%nName: %s%nDate of Birth: %s%nPhone Number: %d%nAccount Type: %s%nBalance: %d",
                AccountNo, CustomerId, name, DOB, phno, accountType, balance);
    }

    public int  increaseBalance(int amount){
        balance+=amount;
        return balance;
    }

    public int decreaseBalance(int amount) throws InsufficientBalanceException{
        if(balance < amount)
            throw new InsufficientBalanceException("Insufficeint Balance ");
        else{
            balance-=amount;
            return balance;
        }
    }

    public int withdraw(int amount) throws InsufficientBalanceException{
        int bal = decreaseBalance(amount);
        Transaction t = new Transaction(nextTransactionId++,this.AccountNo,"WITHDRAW",amount,bal,LocalDate.now(),LocalTime.now());
        this.addTransaction(t);
        return amount;

    }

    public void deposit(int amount){
        int bal = increaseBalance(amount);
        Transaction t = new Transaction(nextTransactionId++, this.AccountNo,"DEPOSIT",amount,bal,LocalDate.now(),LocalTime.now());
        this.addTransaction(t);
    }

    public void addTransaction(Transaction t){
        transactions.add(t);
    }

    public ArrayList<Transaction> getallTransactions(){
        return this.transactions;
    }


}

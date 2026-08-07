package BMS;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import java.util.Scanner;

import BMS.Exceptions.AccountNotFoundException;
import BMS.Exceptions.InsufficientBalanceException;
import BMS.Exceptions.InvalidCredentialsException;
import BMS.Exceptions.InvalidInitialBalanceException;

public class Bank {

    private int nextCustomerId = 1001;
    private int nextAccountNumber = 500001;


    ArrayList<Account> accounts = new ArrayList<>();
    Scanner sc = new Scanner(System.in);


    public Account createAccount(String name, String DOB, long phno, int PIN, String accountType, int balance){
        int cusid = nextCustomerId++;
        int account = nextAccountNumber++;
        Account ac = null;
        if(accountType.equalsIgnoreCase("Savings")){
            try{
            ac = new Savings(name, cusid, DOB, phno, account, PIN, balance, accountType);
            }
            catch(InvalidInitialBalanceException e){
                System.out.println(e.getMessage());
            }
        }
        else if(accountType.equalsIgnoreCase("Current")){
            ac = new Current(name, cusid, DOB, phno, account, PIN, balance, accountType);
        }
        if(ac!=null)
            accounts.add(ac);
        return ac;

    }

    public String deleteAccount(int AcNo) throws AccountNotFoundException{
        for(Account acc:accounts){
            if(acc.getAcNo()==AcNo){
                accounts.remove(acc);
                return "Account Removed Sucessfully";
            }
        }
        throw new AccountNotFoundException("The Entered account Number doesn't exists");
    }

    public Account SearchAccount(int AcNo) throws AccountNotFoundException{
        for(Account ac: accounts){
            if(ac.getAcNo()==AcNo)
                return ac;
        }

        throw new AccountNotFoundException("This Account doesn't Exists");
    }

    public boolean updateDetails(int AcNo) throws AccountNotFoundException{
        Account acc = SearchAccount(AcNo);
        System.out.println("Please enter which field do you want to update: ");
        System.out.println("\n1.Name\n2.Date Of Birth\n3.Phone Number\n4.PIN");
        int op = sc.nextInt();
        sc.nextLine();
        switch (op) {
            case 1:{
                System.out.println("Enter the updated name :");
                String nam = sc.nextLine();
                acc.setName(nam);
                System.out.println("Updated Name successfully");
            }
                break;
            case 2:{
                System.out.println("Enter the updated Date of Birth :");
                String dob = sc.next();
                acc.setDOB(dob);
                System.out.println("Updated Date of Birth successfully");
            }
            break;
            case 3:{
                System.out.println("Enter the updated Phone Number :");
                long phno = sc.nextLong();
                acc.setPhno(phno);
                System.out.println("Updated Phone Number successfully");
            }
            break;
            case 4:{
                System.out.println("Enter the updated PIN :");
                int pin = sc.nextInt();
                acc.setPIN(pin);
                System.out.println("Updated PIN successfully");
            }
            break;               
            default:
                System.out.println("Please Enter the valid option ");
                break;
        }
        return true;
    }

    public ArrayList<Account> getAllAccounts(){
        return accounts;
    }

    public int getStatistics(){
        return accounts.size();
    }

    public Account login(int num,int pin)throws InvalidCredentialsException{
        Account ac = null;
        for(Account acc:accounts){
            if(acc.getAcNo()==num && acc.getPIN()==pin) {
                ac=acc;
                return ac;
            }
        }
        throw new InvalidCredentialsException("Invalid Account Number ot PIN ");
    }

    public int  transfer(int acNo ,int amount,Account sender) throws AccountNotFoundException,InsufficientBalanceException{
            Account receiver = SearchAccount(acNo);
            int amt = sender.decreaseBalance(amount);
            int updated = receiver.increaseBalance(amount);
            int td1 = Account.getTransactionId();
            Transaction t2 = new Transaction(td1, sender.getAcNo(), "TRANFER OUT", amount,amt, LocalDate.now(),LocalTime.now());
            sender.addTransaction(t2);
            int td2 = Account.getTransactionId();
            Transaction t1 = new Transaction(td2, receiver.getAcNo(), "TRANSFER IN", amount,updated, LocalDate.now(),LocalTime.now());
            receiver.addTransaction(t1);
            return sender.getBalance();
    }

    public void saveAccounts(){
        try{
            FileOutputStream fos = new FileOutputStream("accounts.data");
            ObjectOutputStream oos = new ObjectOutputStream(fos) ;

            oos.writeObject(accounts);

            fos.close();
            oos.close();
        }
        catch(IOException e){
            System.out.println("Error while Handling data");
        }
    }
    
    @SuppressWarnings("unchecked")
    public void loadData(){
        try{
            FileInputStream fis = new FileInputStream("accounts.data");
            ObjectInputStream ois = new ObjectInputStream(fis);

            accounts = (ArrayList<Account>) ois.readObject();
            if(!accounts.isEmpty()){
            Account last = accounts.get(accounts.size()-1);

            nextCustomerId = last.getCusId()+1;
            nextAccountNumber = last.getAcNo()+1;
            }

            int maxTransactionId = 56789;

            for(Account acc : accounts){
                for(Transaction t : acc.getallTransactions()){
                    if(t.getTransactionId() > maxTransactionId){
                        maxTransactionId = t.getTransactionId();
                    }

                }
            }

            Account.setNextTransactionId(maxTransactionId + 1);

            ois.close();
            fis.close();
        }
        catch(IOException | ClassNotFoundException e){
            System.out.println("Something went wrong while loading data");
        }
    }
    
}

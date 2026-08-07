package BMS;

import java.util.Scanner;

import BMS.Exceptions.AccountNotFoundException;
import BMS.Exceptions.InsufficientBalanceException;
import BMS.Exceptions.InvalidCredentialsException;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.loadData();
        Scanner sc = new Scanner(System.in);
        System.out.println("please select you role:");
        System.out.println("\n1.Admin \n2.Customer");
        int op = sc.nextInt();
        if(op ==1){
            while(true){
                System.out.println();
                System.out.println("please Enter the valid Options :");
                System.out.println("\n1.Create Account\n2.Delete Account \n3.Search Account \n4.Update Details \n5.Get all details of Accounts  \n6. Get Number of accounts \n7.Exit");
                int opt = sc.nextInt();
                sc.nextLine();
                switch (opt) {
                    case 1:{
                        System.out.println("Please Enter the details of the Customer :(Name,DOB,Phno,PIN,bal,AccountType(Savings or current)");
                        System.out.print("Enter the name of the customer : ");
                        String name = sc.nextLine();
                        System.out.print("Enter the Date of Birth : ");
                        String dob = sc.nextLine();
                        System.out.print("Enter the Phone Number : ");
                        long phno =sc.nextLong();
                        System.out.print("Create a PIN : ");
                        int pin = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter the Accout type : ");
                        String acctype = sc.nextLine();
                        int bal = 0;
                        if(acctype.equalsIgnoreCase("Savings")){
                            System.out.println("Please deposit the intial Balance atleat (500) : ");
                            bal = sc.nextInt();
                        }
                        Account acc = bank.createAccount(name, dob, phno, pin, acctype, bal);
                        bank.saveAccounts();
                        if(acc!=null)
                            System.out.println("Your Acccount has been sucessfully created !!!! ");
                        else
                            System.out.println("Invalid Account type or Add Minimum Initial Balance !! Please check you details ");
                    }
                        break;
                    case 2:{
                        System.out.println("Enter the account Id that you want to delete ");
                        int accid = sc.nextInt();
                        try{
                            bank.deleteAccount(accid);
                            System.out.println("Your Account has been deleted Sucessfully !!!");
                            bank.saveAccounts();
                        }
                        catch (AccountNotFoundException e){
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                    case 3:{
                        System.out.println("Enter the account No that you want to search for :");
                        int accid = sc.nextInt();
                        try{
                            Account details =bank.SearchAccount(accid);
                            System.out.println("Account is found");
                            System.out.println(details);
                        }
                        catch(AccountNotFoundException e){
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                    case 4:{
                        System.out.println("Enter the account Number that you want to update details :");
                        int accid = sc.nextInt();
                        try{
                            bank.updateDetails(accid);
                            bank.saveAccounts();
                        }
                        catch(AccountNotFoundException e){
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                    case 5:{
                        System.out.println(bank.getAllAccounts());
                    }
                    break;
                    case 6:{
                        System.out.println("The Number of Accounts Active in Bank are : "+bank.getStatistics());
                        break;
                    }
                    case 7:{
                        bank.saveAccounts();
                        System.out.println("Thanks for using our Application ");
                        return;
                    }
                    default:
                        System.out.println("Please Enter the valid option");
                        break;
                }
            }
        }
        else{
            System.out.println("Welcome Back Customer please Login to your account ");
            System.out.print("Account Number : ");
            int num = sc.nextInt();
            System.out.print("Enter the PIN : ");
            int pin = sc.nextInt();
            try{
            Account currentuser = bank.login(num,pin);
            System.out.println("Login Sucessfull ");
            while(true){
            System.out.println();
            System.out.println("please Enter the task Options :");
            System.out.println("\n1.Check Balance\n2.Deposit \n3.Withdraw \n4.Transfer Money \n5.Change PIN \n6. View Profile \n7.Transaction History \n8. Logout");
            int opt = sc.nextInt();
            sc.nextLine();
            switch (opt) {
                case 1:{
                    int bal = currentuser.getBalance();
                    System.out.println("The Current Balance of Your account is : "+bal);
                }
                    break;
                case 2:{
                    System.out.print("Enter the amount that you want to deposit : `");
                    int amt = sc.nextInt();
                    currentuser.deposit(amt);
                    bank.saveAccounts();
                    System.out.println("You amount has been deposited Sucessfully ");
                }
                break;
                case 3:{
                    System.out.println("Enter the amount No that you want to withdraw :");
                    int wd = sc.nextInt();
                    try{
                        currentuser.withdraw(wd);
                        System.out.println("Withdrawal Successful.");
                        System.out.println("Remaining Balance : "+ currentuser.getBalance());
                        bank.saveAccounts();
                    }
                    catch(InsufficientBalanceException e){
                        System.out.println(e.getMessage());
                    }
                }
                break;
                case 4:{
                    System.out.println("Enter the account Number that you want to make Transaction :");
                    int accid = sc.nextInt();
                    System.out.println("Please Enter the amount that you want to transfer : ");
                    int amt = sc.nextInt();
                    try{
                        bank.transfer(accid, amt,currentuser);
                        bank.saveAccounts();
                        System.out.println("Transfer Successful.");
                        System.out.println("Current Balance : " + currentuser.getBalance());
                    }
                    catch (InsufficientBalanceException e ){
                        System.out.println(e.getMessage());
                    }
                    catch(AccountNotFoundException e){
                        System.out.println(e.getMessage());
                    }
                }
                break;
                case 5:{
                    System.out.print("please Enter the Pin that you want to reset : ");
                    int p = sc.nextInt();
                    currentuser.setPIN(p);
                    bank.saveAccounts();
                    System.out.println("Your Pin has been updated Sucessfullly");
                }
                break;
                case 6:{
                    System.out.println(currentuser);
                    break;
                }
                case 7:{
                    System.out.println(currentuser.getallTransactions());
                    break;
                }
                case 8:{
                    bank.saveAccounts();
                    System.out.println("Thanks for using our Application ");
                    return;
                }
                default:
                    System.out.println("Please Enter the valid option");
                    break;
                }
            }
        }
        catch(InvalidCredentialsException e){
            System.out.println(e.getMessage());
        }
        sc.close();
        
        }
    }
}

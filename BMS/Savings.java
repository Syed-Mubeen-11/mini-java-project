package BMS;

import BMS.Exceptions.InsufficientBalanceException;
import BMS.Exceptions.InvalidInitialBalanceException;


public class Savings extends Account{
    
    public Savings(String name,int CustomerId, String DOB, long phno, int AcccountNo, int PIN, int balance,String accountType)throws InvalidInitialBalanceException{
        super(name, CustomerId, DOB, phno, AcccountNo, PIN, accountType, balance) ;
        if(balance<500)
            throw new InvalidInitialBalanceException("Your Account must have an Intial Balance of 500");
    }

    @Override
    public int withdraw(int amount) throws InsufficientBalanceException {
        if(balance-amount>=500){
            balance = balance-amount;
            return amount;
        }
        throw new InsufficientBalanceException("You must have Minimum blanace of 500 ");
    
    }
    
}

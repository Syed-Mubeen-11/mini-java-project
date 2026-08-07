package BMS;

import BMS.Exceptions.InsufficientBalanceException;

public interface BankOperations {
    void deposit(int amount);

    int withdraw(int amount) throws InsufficientBalanceException;

    int getBalance();
}

package bank.accounts;

import bank.exceptions.InsufficientFundsException;
import bank.exceptions.InvalidAmountException;
import bank.transactions.Auditable;

public class qCurrentAccount extends Account implements Auditable {

    private final double overdraftLimit;

    //  Constructor  //
    public CurrentAccount(String accountNumber, String accountHolderName, double balance, double overdraftLimit) {
        super(accountNumber, accountHolderName, balance);
        this.overdraftLimit = overdraftLimit;
    }


    @Override
    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Fatal error: Enter a valid amount");
            return;
        }
//Logic for adding amount deposited to the balance via setter and getter
        setBalance(getBalance() + amount);
        System.out.println("Transaction successful!");
        System.out.println("Amount deposited: " + getBalance() + "ksh");

    }

    @Override
    public void withdraw(double amount) {
        if (amount < 0) {
            throw new InvalidAmountException("Fatal error: Amount must be a valid number!");
        }
        else if (amount > (getBalance() + overdraftLimit)) {
throw new InsufficientFundsException("Error: Invalid amount to conduct this transaction");
        } else {
            setBalance(getBalance() - amount);
            IO.println("Successfully withdrew " + amount + "ksh");
        }
    }

@Override
    public String generateAuditTrail(){
    return ("Current Account [" + getAccountNumber() + "] - Holder: " + getAccountHolderName() + " - Current Balance: " + getBalance() + "ksh");
}
}




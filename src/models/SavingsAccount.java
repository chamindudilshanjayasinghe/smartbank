package models;

public class SavingsAccount extends Account {

    private static final double INTEREST_RATE = 2.7;

    public SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public void deposit(double amount) {
        this.balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        if (this.balance >= amount) {
            this.balance -= amount;
        }
    }

    public void applyInterest() {
        this.balance += (this.balance * INTEREST_RATE/100);
    }
}

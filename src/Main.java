import models.SavingsAccount;

public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to SmartBank!");

        SavingsAccount acc = new SavingsAccount("1001", "Chamindu", 1000.0);
        acc.deposit(500.0);
        acc.withdraw(200.0);
        acc.applyInterest();
        System.out.println("Final Balance: " + acc.getBalance());
    }
}
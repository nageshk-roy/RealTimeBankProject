package com.nagesh.bank.app.RealTimeBankProject.threads;
class BankAccount {
    private int balance = 10000;

    // withdraw method ని synchronized చేశాం
    public synchronized void withdraw(String customer, int amount) {
        if (balance >= amount) {
            System.out.println(customer + " withdrawing: " + amount);
            balance -= amount;
            System.out.println(customer + " completed. Remaining balance: " + balance);
        } else {
            System.out.println(customer + " tried to withdraw but insufficient balance!");
        }
    }
}
public class SynchronizeModifier {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        // Two customers (threads)
        Thread t1 = new Thread(() -> account.withdraw("Customer1", 8000));
        Thread t2 = new Thread(() -> account.withdraw("Customer2", 5000));

        t1.start();
        t2.start();
    }
}

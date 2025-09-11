package com.nagesh.bank.app.RealTimeBankProject.threads;

import static java.time.LocalTime.MAX;

public class PrintEvenOrOdd {
    private int number = 1;
    private final int MAX = 20;
    //print odd Numbers
    public synchronized void printOdd() {
        while (number <= MAX) {
            if (number % 2 == 0) { // not odd, wait
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } else {
                System.out.println("Odd Thread: " + number);
                number++;
                notify(); // wake up even thread
            }
        }
    }
    // Print even numbers
    public synchronized void printEven() {
        while (number <= MAX) {
            if (number % 2 == 1) { // not even, wait
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } else {
                System.out.println("Even Thread: " + number);
                number++;
                notify(); // wake up odd thread
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        PrintEvenOrOdd printEvenOrOdd=new PrintEvenOrOdd();
        Thread oddThread = new Thread(() -> printEvenOrOdd.printOdd());

        Thread evenThread = new Thread(() -> printEvenOrOdd.printEven());

        oddThread.start();
        evenThread.start();

    }

}

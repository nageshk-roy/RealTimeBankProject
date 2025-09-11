package com.nagesh.bank.app.RealTimeBankProject.threads;


class LifeCycleOfThread extends Thread {
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is running");
        try { Thread.sleep(1000); } catch(Exception e) {}
    }
}
public class ThreadStateDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new LifeCycleOfThread();
        System.out.println("State after creation: " + t.getState()); // NEW
        t.start();
        System.out.println("State after start(): " + t.getState());  // RUNNABLE
        t.join();
        System.out.println("State after completion: " + t.getState()); // TERMINATED
    }
}

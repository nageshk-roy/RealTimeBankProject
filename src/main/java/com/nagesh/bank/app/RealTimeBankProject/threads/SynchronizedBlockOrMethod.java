package com.nagesh.bank.app.RealTimeBankProject.threads;

public class SynchronizedBlockOrMethod {

    // Synchronized method
    public  synchronized void printMessage(String msg) {
        System.out.println("[" + msg);
        try {
            Thread.sleep(1000); // simulate some work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("]");
    }

    // Same method without synchronization
    public void printMessageWithoutSync(String msg) {
        System.out.println("[" + msg);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("]");
    }
    public static void main(String[] args){
        SynchronizedBlockOrMethod shared = new SynchronizedBlockOrMethod();
        // Threads using synchronized method
        Thread t1 = new Thread(() -> shared.printMessage("Hello"));
        Thread t2 = new Thread(() -> shared.printMessage("World"));

        System.out.println("=== With synchronized ===");
        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Threads using non-synchronized method
        Thread t3 = new Thread(() -> shared.printMessageWithoutSync("Hello"));
        Thread t4 = new Thread(() -> shared.printMessageWithoutSync("World"));

        System.out.println("\n=== Without synchronized ===");
        t3.start();
        t4.start();
    }


}

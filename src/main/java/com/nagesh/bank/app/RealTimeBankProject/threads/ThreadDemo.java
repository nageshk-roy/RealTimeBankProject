package com.nagesh.bank.app.RealTimeBankProject.threads;

import java.util.concurrent.CompletableFuture;

class MyThread extends Thread{
    @Override
    public void run() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("MyThread");
    }
}
class MyThread2 implements  Runnable{
    @Override
    public void run() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {}
        System.out.println("MyThread2");
    }
}


public class ThreadDemo {
  static void sendSms(String messsage){
        System.out.println(messsage);
    }
    static void sendEmail(String messsage){
        System.out.println(messsage);
    }
    static void sendPush(String messsage){
        System.out.println(messsage);
    }
    public static void main(String[] args) {
        MyThread myThread = new MyThread();
        myThread.start();
        MyThread myThread1 = new MyThread();
        myThread1.start();
       // MyThread2 myThread2 = new MyThread2();
        Thread t1 = new Thread(new  MyThread2());
        t1.start();
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello");
        System.out.println("future:::::::::"+future.join()); // non-blocking way to get result

        CompletableFuture<Void> future1 =
                CompletableFuture.runAsync(() -> {
                    System.out.println("Task running in: " + Thread.currentThread().getName());
                });
       future.join(); // waits for completion
        CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> "Task1");
        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> "Task2");

        CompletableFuture<Void> all = CompletableFuture.allOf(f1, f2);
        all.join();

        System.out.println(f1.join() + " & " + f2.join()); // Task1 & Task2
        CompletableFuture<Void> sms = CompletableFuture.runAsync(() -> sendSms("Txn Done"));
        CompletableFuture<Void> email = CompletableFuture.runAsync(() -> sendEmail("Txn Done"));
        CompletableFuture<Void> push = CompletableFuture.runAsync(() -> sendPush("Txn Done"));

        CompletableFuture.allOf(sms, email, push).join();
        System.out.println("All notifications sent!");



    }
}

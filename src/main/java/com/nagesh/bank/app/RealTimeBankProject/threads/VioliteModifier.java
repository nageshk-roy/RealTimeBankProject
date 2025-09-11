package com.nagesh.bank.app.RealTimeBankProject.threads;

public class VioliteModifier {
    private  boolean running = true;

    public void stop() {
        running = false; // visible immediately to all threads
    }

    public void doWork() {
        while (!running) {
            // keep working until stop() is called

            System.out.println(running);
        }
        System.out.println("Stopped!");
    }
    public static void main(String[] args) {
        VioliteModifier violiteModifier = new VioliteModifier();
        violiteModifier.doWork();
        violiteModifier.stop();


    }
}

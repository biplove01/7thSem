package org.example.Part1.Q13;

// b) Extending Thread class
class MyThread extends Thread {
    public void run() {
        System.out.println("Extending Thread: Running...");
    }
}

// a) Implementing Runnable
class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Implementing Runnable: Running...");
    }
}

public class ThreadBasics {
    public static void main(String[] args) throws InterruptedException {
        // Initialization
        MyThread t1 = new MyThread();
        Thread t2 = new Thread(new MyRunnable());

        // d) Setting and Getting Priorities
        t1.setPriority(Thread.MIN_PRIORITY); // 1
        t2.setPriority(Thread.MAX_PRIORITY); // 10
        System.out.println("T1 Priority: " + t1.getPriority());
        System.out.println("T2 Priority: " + t2.getPriority());

        // c) isAlive() and join()
        System.out.println("Before Start - T1 Alive: " + t1.isAlive());
        t1.start();
        t2.start();
        System.out.println("After Start - T1 Alive: " + t1.isAlive());

        t1.join(); // Wait for t1 to finish
        t2.join(); // Wait for t2 to finish
        System.out.println("After Join - T1 Alive: " + t1.isAlive());
    }
}
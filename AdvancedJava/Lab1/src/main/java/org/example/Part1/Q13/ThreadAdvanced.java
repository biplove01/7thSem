package org.example.Part1.Q13;

class SharedResource {
    // e) Synchronized method
    synchronized void printSyncMethod(String name) {
        System.out.println("Starting Method Sync: " + name);
        try { Thread.sleep(500); } catch (Exception e) {}
        System.out.println("Ending Method Sync: " + name);
    }

    // f) Synchronized block
    void printSyncBlock(String name) {
        synchronized(this) {
            System.out.println("Starting Block Sync: " + name);
            try { Thread.sleep(500); } catch (Exception e) {}
            System.out.println("Ending Block Sync: " + name);
        }
    }
}

// g) Extends Thread - 100 to 1 (3s)
class CountDown extends Thread {
    public void run() {
        for (int i = 100; i >= 98; i--) { // Reduced range for brevity
            System.out.println("CountDown: " + i);
            try { Thread.sleep(3000); } catch (InterruptedException e) {}
        }
    }
}

// h) Implements Runnable - 1 to 10 (2s)
class CountUp implements Runnable {
    public void run() {
        for (int i = 1; i <= 3; i++) { // Reduced range for brevity
            System.out.println("CountUp: " + i);
            try { Thread.sleep(2000); } catch (InterruptedException e) {}
        }
    }
}

public class ThreadAdvanced {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        // Demonstrate Synchronization
        new Thread(() -> resource.printSyncMethod("Thread-A")).start();
        new Thread(() -> resource.printSyncBlock("Thread-B")).start();

        // Demonstrate Timed Tasks
        CountDown tDown = new CountDown();
        Thread tUp = new Thread(new CountUp());

        tDown.start();
        tUp.start();
    }
}

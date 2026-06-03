package SemaphoreLock;

public class Main {
    public static void main (String[] args) {
        System.out.println("Semaphore Lock demo");

        SharedResource obj = new SharedResource();

        Thread t1 = new Thread(() -> {
            obj.process();
        });
        Thread t2 = new Thread(() -> {
            obj.process();
        });
        Thread t3 = new Thread(() -> {
            obj.process();
        });
        Thread t4 = new Thread(() -> {
            obj.process();
        });

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}

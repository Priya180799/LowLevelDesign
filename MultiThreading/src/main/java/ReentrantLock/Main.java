package ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main (String[] args) {
        System.out.println("Reentrant Lock demo");
        ReentrantLock lock = new ReentrantLock(); // lock common to both obj
        SharedResource obj1 = new SharedResource();
        SharedResource obj2 = new SharedResource();

        Thread t1 = new Thread(() -> {
                obj1.process(lock);
        });
        Thread t2 = new Thread(() -> {
                obj2.process(lock);
        });
        t1.start();
        t2.start();
    }
}



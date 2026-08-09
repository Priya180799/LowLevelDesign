package DeadLock;

public class DeadLock {
    private static final Object lock1= new Object();
    private static final Object lock2= new Object();

     static void main (String[] args) {
        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Lock1 acquired by t1");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("t1 waiting for lock 2");

                synchronized (lock2) {
                    System.out.println("Lock2 acquired by t1");
                }
            } // a lock is held until the thread exits the entire synchronized block,
            // not until it executes a particular statement.
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Lock2 acquired by t2");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("t2 waiting for lock 1");

                synchronized (lock1) {
                    System.out.println("Lock1 acquired by t2");
                }
            }
        });

        t1.start();
        t2.start();
    }
};

package SemaphoreLock;


import java.util.concurrent.Semaphore;

public class SharedResource {
    Semaphore lock = new Semaphore(2); // no of threads to allow
    public void process(){
        try{
            lock.acquire();
            System.out.println(Thread.currentThread().getName() + "enters");
            Thread.sleep(4000);
        }
        catch(InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        finally {
            System.out.println(Thread.currentThread().getName() + "exits");
            lock.release();
        }
    }
}
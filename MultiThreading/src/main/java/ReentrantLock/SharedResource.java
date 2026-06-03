package ReentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class SharedResource {

    public void process(ReentrantLock lock){
        try{
            lock.lock();
            System.out.println(Thread.currentThread().getName() + "enters");
            Thread.sleep(5000);
        }
        catch(InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        finally {
            System.out.println(Thread.currentThread().getName() + "exits");
            lock.unlock();
        }
    }
}

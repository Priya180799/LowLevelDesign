package ReadWriteLock;

import java.util.concurrent.locks.ReadWriteLock;

public class SharedUser {

    public void reads(ReadWriteLock lock){
        try{
            lock.readLock().lock();
            System.out.println(Thread.currentThread().getName() + " acquires lock");
            Thread.sleep(4000);
        }
        catch(InterruptedException e){
            // handling
        }
        finally{
            System.out.println("Lock released by " + Thread.currentThread().getName());
            lock.readLock().unlock();
        }
    }

    public void writes(ReadWriteLock lock){
        try{
            lock.writeLock().lock();
            System.out.println(Thread.currentThread().getName() + " acquires lock");
            Thread.sleep(4000);
        }
        catch(InterruptedException e){
            // handling
        }
        finally{
            System.out.println("Lock released by " + Thread.currentThread().getName());
            lock.writeLock().unlock();
        }
    }
}

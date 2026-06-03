package StampedLock;

import java.util.concurrent.locks.StampedLock;

public class Distance {
    int x;
    int y;
    private final StampedLock lock= new StampedLock();
    public Distance(int x, int y){
        this.x= x;
        this.y=y;
    }

    // optimistic Read + fallback
    public double calculateDistance(){
        long stamp = lock.tryOptimisticRead();
        int dx=x;
        int dy=y;
        System.out.println("Optimistic Read locking strategy");
        if(!lock.validate(stamp)){ // validate() returns true - if data unchanged
            stamp = lock.readLock();
            System.out.println("Converted to read lock");
            try{
                dx=this.x; // reads updated instance variable not local value
                dy=this.y;
            }
            catch(Exception e){
                System.out.println("Exception handled while try to acquiring read lock");
            }
            finally {
                lock.unlockRead(stamp);
                System.out.println("Releasing read lock");
            }
        }
        return Math.sqrt((dx*dx) + (dy*dy));
    }

    // write - Exclusive lock
    public void updateDistance(int newx, int newy){
        System.out.println("Exclusive write lock");
        long stamp=lock.writeLock();
        try{
            this.x=newx;
            this.y=newy;
        }
        catch(RuntimeException e){
            throw new RuntimeException(e);
        }
        finally {
            lock.unlockWrite(stamp);
            System.out.println("Updated value");
        }
    }

    // Read + write operation
    public void moveIfAtOrigin(int newX, int newY){
        long stamp= lock.readLock();
        try{
            while(x==0 && y==0){
                long writeStamp = lock.tryConvertToWriteLock(stamp);
                // returns 0 if conversion to write lock fails
                System.out.println("Converting to write lock since it is at origin");
                if(writeStamp!=0) {
                    System.out.println("Conversion to write lock success");
                    stamp = writeStamp;
                    this.x=newX;
                    this.y=newY;
                }
                else{
                    System.out.println("Conversion to write lock failed");
                    lock.unlockRead(stamp); // unlock read
                    stamp = lock.writeLock(); // manually acquire write lock
                }

            }
        }
        finally{
            System.out.println("Lock is released - read/write");
            lock.unlock(stamp);
        }
    }

}

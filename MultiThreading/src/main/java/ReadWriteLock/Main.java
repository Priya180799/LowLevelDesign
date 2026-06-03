package ReadWriteLock;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Main {

    public static void main(String[] args){
    ReadWriteLock lock = new ReentrantReadWriteLock();
    SharedUser reader1 = new SharedUser();
    SharedUser reader2 = new SharedUser();
    SharedUser writer = new SharedUser();

    Thread t1 = new Thread(() -> {
        reader1.reads(lock);
    });
    Thread t2 = new Thread(() -> {
        reader2.reads(lock);
    });
    Thread t3 = new Thread(() -> {
        writer.writes(lock);
    });

    t1.start();
    t2.start();
    t3.start();
}

}

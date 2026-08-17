package ThreadTopics;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ThreadConnectionPool {
    int maxConnections;
    BlockingQueue<Integer> queue;

    public ThreadConnectionPool(int maxConnections) {
        this.maxConnections = maxConnections;
        // threads waiting on take() are served FIFO
        this.queue = new LinkedBlockingQueue<Integer>(maxConnections);

        for (int i = 1; i <= maxConnections; i++) {
            queue.offer(i);
        }
    }

    public int acquireConnection() {
        try {
            return queue.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore interrupt
            throw new RuntimeException("Thread interrupted while waiting for connection");
        }
    }

    public void releaseConnection(int connection) {
        if (connection > 0) { // optional check
            queue.offer(connection);
        }
    }
}

package ProducerConsumerSynchronized;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer{
    private Queue<Integer> sharedBuffer;
    private int capacity;

    public  ProducerConsumer(int capacity) {
        sharedBuffer = new LinkedList<>();
        this.capacity= capacity;
    }
    public synchronized void produce(int item) throws InterruptedException{
        //while cuz multiple wake threads will try to enter this loop
        // if won't work
        while (sharedBuffer.size()== capacity) {
            System.out.println("Queue is full, Producer needs to wait!");
            wait();
        }

        sharedBuffer.add(item); // add throws exception unlike offer
        System.out.println("Produced: " + item);
        notifyAll(); // notifies all available threads producer/consumer
    }

    public synchronized void consume() throws InterruptedException {
        while (sharedBuffer.isEmpty()) {
            System.out.println("Queue is empty, Consumer needs to wait!");
            wait();
        }

        int consumedItem = sharedBuffer.poll();
        System.out.println("Consumed:" + consumedItem);
        notifyAll();
    }
}

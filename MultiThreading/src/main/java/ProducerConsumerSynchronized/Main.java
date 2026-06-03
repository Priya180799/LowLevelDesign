package ProducerConsumerSynchronized;

public class Main {
    public static void main (String[] args) {
        System.out.println("Producer Consumer demo");
        ProducerConsumer obj = new ProducerConsumer(2);
        Thread producerThread = new Thread(() -> {
            try {
                for (int i = 1; i < 5; i++) {
                    obj.produce(i);
                }
            } catch (Exception e) {
                // exception handling
            }
        });
        Thread consumerThread = new Thread(() -> {
            try {
                for (int i = 1; i < 5; i++) {
                    obj.consume();
                }
            } catch (Exception e) {
                // exception handling
            }
        });
        producerThread.start();
        consumerThread.start();
    }
}


package Future;

import java.util.concurrent.*;
import ThreadPoolExecutor.CustomRejectedExecutionHandler;
import ThreadPoolExecutor.CustomThreadFactory;

public class FutureExample {
    static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(3, 5, 10, TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(3), new CustomThreadFactory(), new CustomRejectedExecutionHandler());
        executor.allowCoreThreadTimeOut(true); // to enable keepAlive time
        // submit a task
        Future<?> futureObj = executor.submit(() -> { // runnable
            try {
                Thread.sleep(12000);
                System.out.println("Task to be executed by " + Thread.currentThread().getName());
            } catch (Exception e) {
                // handled
            }
        });
        System.out.println("Is task done? " + futureObj.isDone());

        try {
            futureObj.get(2, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            System.out.println("Timeout Exception occured");
        } catch (Exception e) {
            // exception handled
        }
//
        try {
            futureObj.get();
        } catch (Exception e) {
            // handled
        }

        System.out.println("Is task completed? " + futureObj.isDone());
        System.out.println("Is task canceled? " + futureObj.isCancelled());
        executor.shutdown();

        Future<Integer> futureObj2 = executor.submit(() -> {
            try {
                Thread.sleep(1200);
                System.out.println("Task to be executed by " + Thread.currentThread().getName());
            } catch (Exception e) {
                // handled
            }
            return 10; // callable
        });

    }
}

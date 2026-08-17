package ThreadPoolExecutor;

import java.util.concurrent.*;

public class Main {
    static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(3, 5, 10, TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(3), new CustomThreadFactory(), new CustomRejectedExecutionHandler());
        executor.allowCoreThreadTimeOut(true); // to enable keepAlive time
        // submit a task
        for(int i=0;i<8;i++){
            executor.submit(() -> {
                try{
                    Thread.sleep(3000);
                }
                catch(Exception e){
                    // handle exception
                }
                System.out.println("Task processed by " + Thread.currentThread().getName());
            });
        }
        executor.shutdown();

    }
}





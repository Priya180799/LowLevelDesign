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
    class CustomThreadFactory implements ThreadFactory {

        @Override
        public Thread newThread(Runnable r) {
            //Runnable data type is used for an object containing a specific block of logic that can be executed.
            Thread t= new Thread(r);
            t.setDaemon(false);
            t.setPriority(Thread.NORM_PRIORITY);
            return t;
        }
    }

     class CustomRejectedExecutionHandler implements RejectedExecutionHandler{

        @Override
        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            System.out.println("Task Rejected" + r.toString());
        }
    }




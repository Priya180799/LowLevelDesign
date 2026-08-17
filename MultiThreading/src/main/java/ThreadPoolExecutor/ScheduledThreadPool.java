package ThreadPoolExecutor;

import java.util.concurrent.*;

public class ScheduledThreadPool {
    public static void main(String[] args){
        ScheduledExecutorService tp= Executors.newScheduledThreadPool(5);
        //Method 1
        tp.schedule(() -> {
            // schedules a runnable task after specific delay, task runs only once
            System.out.println("Schedule method Runnable demo");
        },3, TimeUnit.SECONDS);
        //Method 2
        Future<String> obj= tp.schedule(() -> {
            // schedules a callable task after specific delay, task runs only once
            return "Schedule method Callable demo";
        },2, TimeUnit.SECONDS);

        try{
            System.out.println(obj.get());
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
        // Method 3
        Future<?> obj2=tp.scheduleAtFixedRate(() -> { // runnable hence ? in future data type
            // schedules a runnable task after specific delay, task runs only once
            System.out.println("Schedule method at fixed rate demo");
        },3,2, TimeUnit.SECONDS);
        // initial delay - first time when task runs and period is interval bwn any 2 tasks

        try{
            Thread.sleep(5000);
            obj2.cancel(true);
        }
        catch(InterruptedException e){
            // handled
        }
        // Method 4
        Future<?> obj3=tp.scheduleWithFixedDelay(() -> { // runnable hence ? in future data type
            // schedules a runnable task after specific delay, task runs only once
            System.out.println("Schedule method at fixed delay demo");
        },3,2, TimeUnit.SECONDS);
        // initial delay - first time when task runs and delay is time after previous task is completed

        try{
            Thread.sleep(5000);
            obj3.cancel(true);
        }
        catch(InterruptedException e){
            // handled
        }
        tp.shutdownNow();
    }
}

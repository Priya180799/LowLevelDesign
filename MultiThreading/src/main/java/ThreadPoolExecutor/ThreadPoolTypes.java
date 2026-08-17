package ThreadPoolExecutor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;

public class ThreadPoolTypes {
    static void main(String[] args){
        // newFixedThreadPool
        ExecutorService tp1= Executors.newFixedThreadPool(4);
        tp1.submit(() -> "an async task");
        // cached thread pool
        ExecutorService tp2= Executors.newCachedThreadPool();
        // work stealing executor
        //ExecutorService tp3 = Executors.newWorkStealingPool();
        //A standard thread pool's submit() method only knows how to process Runnable or Callable objects.
        // A RecursiveTask does not implement either of those interfaces, so the compiler rejects it.
        // ComputeSumTask should have extended runnable or callable to use newWS pool
        ForkJoinPool tp3= new ForkJoinPool();
        Future<Integer> obj = tp3.submit(new ComputeSumTask(1, 50));

            try{
                System.out.println(obj.get());
            }
            catch(Exception e){
                // handled
            }


    }
}

package Future;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CompletableFutureMethods {
    static void main (String[] args){
        // Method 1 - supplyAsync
        try {
            CompletableFuture<String> task = CompletableFuture.supplyAsync(() -> {
                // some task to be completed
                return "Task Completed";
            });
            System.out.println(task.get());
        }
        catch(Exception e) {
            // handled
        }
        // Method 2 - thenApply & thenApplySync & thenAccept
        CompletableFuture<List<Integer>> task = CompletableFuture.supplyAsync(() -> {
            // some task to be completed
            System.out.println("Thread used for supplyAsync: "+ Thread.currentThread().getName());
            return new ArrayList<>(Arrays.asList(2,3));
        }).thenApply((List<Integer> list) -> {
            System.out.println("Thread used for thenApply: "+ Thread.currentThread().getName());
            list.add(4);
            return list;
        }).thenApplyAsync((List<Integer> list) ->{
            System.out.println("Thread used for thenApplyAsync: "+ Thread.currentThread().getName());
            list.add(5);
            return list;
        });
        // Method 3 - thenAccept & thenAcceptAsync
        CompletableFuture<Void> task2 =task.thenAccept((List<Integer> list) ->{
            System.out.println("Final Ans " + list);
        });

        try{
           System.out.println(task.get());
       } catch (Exception e) {
           throw new RuntimeException(e);
       }

    }
}

package ThreadTopics;

public class ThreadLocalEg {
    public static void main(String[] args){
        ThreadLocal<String> obj= new ThreadLocal<>();
        obj.set(Thread.currentThread().getName()); // main thread

        Thread t1= new Thread(() -> {
            obj.set(Thread.currentThread().getName()); // t1
            // once task is conpleted, remove the assignment
            obj.remove();
            System.out.println("New thread");
        });
        t1.start();
        System.out.println(obj.get());
    }
}

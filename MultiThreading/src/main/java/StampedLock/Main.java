package StampedLock;

public class Main {
    public static void main (String[] args) {
        int x = 2, y = 5;
        Distance obj = new Distance(x, y);

        Thread t1 = new Thread(() -> {
            double d = obj.calculateDistance();
            System.out.println("Current distance from origin is " + d);
        });

        Thread t2 = new Thread(() -> {
            double d = obj.calculateDistance();
            System.out.println("Current distance from origin is " + d);
        });

        Thread t3 = new Thread(() -> {
            double d = obj.calculateDistance();
            System.out.println("Current distance from origin is " + d);
        });

        Thread writer = new Thread(() -> {
            obj.updateDistance(10, 10);
            System.out.println("Writer updated value");
        });
        Thread converter = new Thread(() -> {
            obj.moveIfAtOrigin(20, 30);
            System.out.println("Moved from origin");
        });
        Thread writer2 = new Thread(() -> {
            obj.updateDistance(0, 0);
            System.out.println("Writer updated value");
        });
        Thread converter2 = new Thread(() -> {
            obj.moveIfAtOrigin(20, 30);
            System.out.println("Moved from origin");
        });

        t1.start();
        writer2.start();
        converter.start();
        t2.start();
        writer.start();
        converter2.start();
        t3.start();
    }

}

import PaymentStrategy.PaymentStrategy;

public class CashPayment implements PaymentStrategy {

    public CashPayment(double fee) {

    }

    @Override
    public void pay(double fee) {
        System.out.println("Paid " + fee + " using Cash.");
    }
}
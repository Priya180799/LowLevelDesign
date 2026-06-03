public class CardPayment implements PaymentStrategy{

    public CardPayment(double fee){
    }

    @Override
    public void pay(double fee) {
        // simple stubbed implementation for demonstration
        System.out.println("Processing card payment: amount=" + fee);
    }

}
public class Payment {
    private double fee;
    private PaymentStrategy paymentStrategy; //Payment strategy interface

    public Payment(double fee, PaymentStrategy paymentStrategy) {
        this.fee = fee;
        this.paymentStrategy = paymentStrategy;
    }

    public double getFee() {
        return fee;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void pay(){
        if(fee>0) paymentStrategy.pay(fee);
        else System.out.println("No payment required.");
    }
}
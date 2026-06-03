
import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args) {
        System.out.println("Hello, Parking Lot System!");
        // Initialize parking spots
        List<ParkingSpot> parkingSpots = new ArrayList<>();
        parkingSpots.add(new TwoWheelerSpot(1,new Position(1,1)));
        parkingSpots.add(new FourWheelerSpot(2,new Position(4,4));
        // Create parking lot
        ParkingLot parkingLot = new ParkingLot(parkingSpots);
        // Create entry gate
        Gate gate = new Gate(1,"Main Gate", new Position(0,0));
        //Create fee strategies using strategy pattern
        ParkingFeeStrategy hourlyFeeStrategy = new HourlyFeeStrategy();
        ParkingFeeStrategy dailyFeeStrategy = new dailyFeeStrategy();
        // Create vehicles using factory pattern
        Vehicle bike = VehicleFactory.createVehicle("TS1234", VehicleType.TwoWheeler,hourlyFeeStrategy);
        Vehicle car = VehicleFactory.createVehicle("TS5678", VehicleType.FourWheeler,dailyFeeStrategy);
        //park Vehicles
        ParkingSpot carSpot=parkingLot.parkVehicle(car, gate.getPosition());
        ParkingSpot bikeSpot=parkingLot.parkVehicle(bike, gate.getPosition());
        //Payment Strategies
        Scanner scanner=new Scanner(System.in);
        System.out.println("Select Payment Strategy: 1. Cash);
        Sysem.out.println("2. Card");
        int paymentMethod=scanner.nextInt();
        //Process Payments
        if(carSpot!=null) {
            double carFee = car.calculateFee(2,car.getVehicleType());
            PaymentStrategy carPaymentStrategy = getPaymentStrategy(paymentMethod, carFee);
            carPaymentStrategy.pay(carFee);
            parkingLot.vacateSpot(carSpot, car);
        }
        if(bikeSpot!=null) {
            double bikeFee = bike.calculateFee(3,bike.getVehicleType());
            PaymentStrategy bikePaymentStrategy = getPaymentStrategy(paymentMethod, bikeFee);
            bikePaymentStrategy.pay(bikeFee);
            parkingLot.vacateSpot(bikeSpot, bike);
        }

        private static PaymentStrategy getPaymentStrategy(int paymentMethod, double fee) {
            switch (paymentMethod) {
                case 1:
                    return new CashPayment(fee);
                case 2:
                    return new CardPayment(fee);
                default:
                    throw new IllegalArgumentException("Invalid payment method");
            }

    }
}

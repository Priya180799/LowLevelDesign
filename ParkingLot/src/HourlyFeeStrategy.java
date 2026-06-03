public class HourlyFeeStrategy implements ParkingFeeStrategy {

    @Override
    public double calculateFee(long duration, VehicleType vehicleType) {
        switch (vehicleType) {
            case TwoWheeler:
                return duration * 10;
            case FourWheeler:
                return duration * 20;
            default:
                throw new IllegalArgumentException("Unsupported vehicle type: " + vehicleType);
        }
    }
}
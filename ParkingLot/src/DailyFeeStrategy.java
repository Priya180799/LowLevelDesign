public class DailyFeeStrategy implements ParkingFeeStrategy{
    public double calculateFee(long duration, VehicleType vehicleType) {
        //long days = (duration / (1000 * 60 * 60 * 24)) + 1;
        switch(vehicleType){
            case FourWheeler -> {
                return 200 * duration;
            }
            case TwoWheeler -> {
                return 400 * duration;
            }
        }
        return 0;
    }
}
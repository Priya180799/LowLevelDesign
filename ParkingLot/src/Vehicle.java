public class Vehicle{
    private  String licensePlate;
    private  VehicleType vehicleType;
    private ParkingFeeStrategy feeStrategy;

    Vehicle(String licensePlate, VehicleType vehicleType, ParkingFeeStrategy feeStrategy){
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.feeStrategy = feeStrategy;
    }

    public String getLicensePlate(){
        return  licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
    public ParkingFeeStrategy getFeeStrategy() {
        return feeStrategy;
    }
    public double calculateFee(long duration){
        return feeStrategy.calculateFee(duration, vehicleType);
    }
}
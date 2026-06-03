public class VehicleFactory{
    public static Vehicle createVehicle(String licensePlate, VehicleType vehicleType,FeeStrategy feeStrategy){
        if(vehicleType == VehicleType.TwoWheeler){
            return new TwoWheeler(licensePlate,vehicleType,feeStrategy);
        } else if(vehicleType == VehicleType.FourWheeler){
            return new FourWheeler(licensePlate,vehicleType,feeStrategy);
        }
        else throw new IllegalArgumentException("Invalid Vehicle Type");
    }
}
public class ParkingSpot {
    private Vehicle vehicle;
    private  SpotType spotType;
    private  int id;
    Position position;
    private boolean isOccupied;

    ParkingSpot(SpotType spotType, int id, Position position){
        this.spotType = spotType;
        this.id = id;
        this.position = position;
        this.isOccupied = false;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getId() {
        return id;
    }

    public Position getPosition() {
        return position;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void park(Vehicle vehicle){ // use synchronized if multiple entry gates so multi-threading
        if(!isOccupied && vehicle.getVehicleType() == spotType){
            this.isOccupied = true;
            this.vehicle = vehicle;

        } else {
            throw new IllegalArgumentException("Invalid vehicle type or spot already occupied.");
        }

    }

    public void vacate(){
       if(isOccupied) {
           this.isOccupied = false;
           this.vehicle = null;
       }
       else {
           throw new IllegalArgumentException("Spot is already vacant.");
       }
    }
}
package ParkingLot;

public class CarParkingSpot extends ParkingSpot{
    
    public CarParkingSpot(int spotNumber){
        super(spotNumber,"Car");
    }

    @Override 
    public boolean canParkVehicle(Vehicle vehicle){
        return vehicle != null && "Car".equalsIgnoreCase(vehicle.getVehicleType());
    }
}

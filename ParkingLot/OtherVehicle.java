package ParkingLot;

public class OtherVehicle extends Vehicle{ 
        
    public OtherVehicle(String licensePlate,ParkingFeeStrategy parkingFeeStrategy){
        super(licensePlate, "Other Vehicles", parkingFeeStrategy);
    }
}


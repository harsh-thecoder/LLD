package ParkingLot;

public class CarVehicle extends Vehicle{
     public CarVehicle(String licensePlate,ParkingFeeStrategy parkingFeeStrategy){ 
        super(licensePlate, "Car", parkingFeeStrategy);
    }
}

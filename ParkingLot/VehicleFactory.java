package ParkingLot;

public class VehicleFactory {
    
    public static Vehicle createVehicle(String vehicleType,String licensePlate, 
        ParkingFeeStrategy parkingFeeStrategy){
            if(vehicleType.equalsIgnoreCase("Car")){
                return new CarVehicle(licensePlate,parkingFeeStrategy);
            }

            return new OtherVehicle(licensePlate, parkingFeeStrategy);
        }
}

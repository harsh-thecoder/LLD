package GoodCode;

public class VehicleFactory {
    public static vehicle getVehicle(String vehicleType){
        if(vehicleType.equals("car")){
            return new Car();
        } else if(vehicleType.equals("Truck")){
            return new Truck();
        } else if (vehicleType.equals("Bus")) {
            return new Bus();
        } else {
            throw new IllegalArgumentException("Unknown Vehicle Type");
        }
    }
}

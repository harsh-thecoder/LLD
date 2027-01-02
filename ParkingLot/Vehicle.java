package ParkingLot;

public abstract class Vehicle {
    protected String licensePlate;
    protected String vehicleType;
    private ParkingFeeStrategy parkingFeeStrategy;

    public Vehicle(String licensePlate,String vehicleType,ParkingFeeStrategy parkingFeeStrategy){
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
        this.parkingFeeStrategy = parkingFeeStrategy;
    }

    public String getVehicleType(){
        return vehicleType;
    }

    public String getLicensePlate(){
        return licensePlate;
    }

    public double calculateFee(int duration, DurationType durationType){
        return parkingFeeStrategy.calculateFee("Car", duration, durationType);
    }
}

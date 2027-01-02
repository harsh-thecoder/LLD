package ParkingLot;

public interface ParkingFeeStrategy {
    double calculateFee(String VehicleType, int duration, DurationType durationType);
}

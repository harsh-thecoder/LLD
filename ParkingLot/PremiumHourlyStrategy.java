package ParkingLot;

/*
    Only show one or two examples as speed is most Important here
*/
public class PremiumHourlyStrategy implements ParkingFeeStrategy{
    
    @Override 
    public double calculateFee(String vehicleType,int duration,DurationType durationType){
        switch (vehicleType.toLowerCase()) {
            case "car":
                return durationType == DurationType.HOURS
                ? duration * 20.0 
                : duration * 20.0 * 24;
    
            default:
                return durationType == DurationType.HOURS
                ? duration * 25.0 
                : duration * 25.0 * 24;
                
        }
    }
}

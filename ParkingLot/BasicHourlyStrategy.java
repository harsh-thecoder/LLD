package ParkingLot;

/*
    Only show one or two examples as speed is most Important here
*/
public class BasicHourlyStrategy implements ParkingFeeStrategy{
      
    @Override 
    public double calculateFee(String vehicleType,int duration,DurationType durationType){
        switch (vehicleType.toLowerCase()) {
            case "car":
                return durationType == DurationType.HOURS
                ? duration * 10.0 
                : duration * 10.0 * 24;
    
            default:
                return durationType == DurationType.HOURS
                ? duration * 15.0 
                : duration * 15.0 * 24;
                
        }
    }
}

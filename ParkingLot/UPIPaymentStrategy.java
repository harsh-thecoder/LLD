package ParkingLot;

public class UPIPaymentStrategy implements PaymentStrategy{
    
    @Override 
    public void processPayment(double amount){
        System.out.println("Payment processed with UPI of Rupees " + amount);
    }
}

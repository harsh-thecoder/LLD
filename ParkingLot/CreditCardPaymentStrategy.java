package ParkingLot;

public class CreditCardPaymentStrategy implements PaymentStrategy{
    
    @Override 
    public void processPayment(double amount){
        System.out.println("Payment Processed with Credit Card of Rupees " + amount);
    }
}

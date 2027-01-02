package ParkingLot;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
    1. At first there will be some basic entities like Vehicle, ParkingSpot, Parkinglot
    2. We are using strategy for Parking first -> ParkingFeeStrategy, BasicHourly, PremiumHourly
    3. Create an extendible Vehicle object -> Vehicle, CarVehicle,..... (can have otherVehicle further)
    4. We are using factory for vehicle creation -> VehicleFactory
    5. Then again strategy for Payment -> PaymentStrategy, UPIPaymentStrategy, CreditCardPaymentStrategy, Payment
    6. Everywhere show a small Implementation like here we are using just car for every small thing

*/
public class ParkingLotMain {
    public static void main(String[] args) {
        List <ParkingSpot> parkingSpots = new ArrayList<>();
        parkingSpots.add(new CarParkingSpot(1));
        parkingSpots.add(new CarParkingSpot(3));
        parkingSpots.add(new CarParkingSpot(2));
        parkingSpots.add(new CarParkingSpot(4));

        Parkinglot parkinglot = new Parkinglot(parkingSpots);
        
        ParkingFeeStrategy basicParkingFeeStrategy = new BasicHourlyStrategy();
        ParkingFeeStrategy premiumParkingFeeStrategy = new PremiumHourlyStrategy();
        Vehicle marutiCar = new CarVehicle("MH12UV5659", basicParkingFeeStrategy);
        Vehicle bmwCar = new CarVehicle("MH12UV9999", premiumParkingFeeStrategy);
        
        ParkingSpot marutiParkingSpot = parkinglot.parkVehicle(marutiCar);
        ParkingSpot bmwParkingSpot = parkinglot.parkVehicle(bmwCar);

       
        Scanner scanner = new Scanner(System.in);
       

        if(marutiParkingSpot != null){
            System.out.println("Enter the payment method for Parking fees : ");
            System.out.println("1 for Credit Card");
            System.out.println("2 for UPI");
            int paymentMethod = scanner.nextInt();
            double marutiCarFee = marutiCar.calculateFee(2, DurationType.HOURS);
            PaymentStrategy marutiCarPaymentStrategy = getPaymentStrategy(paymentMethod);
            marutiCarPaymentStrategy.processPayment(marutiCarFee);
            parkinglot.vacateSpot(marutiParkingSpot, marutiCar);
        }

        if(bmwParkingSpot != null){
            System.out.println("Enter the payment method for Parking fees : ");
            System.out.println("1 for Credit Card");
            System.out.println("2 for UPI");
            int paymentMethod = scanner.nextInt();
            double bmwCarFee = bmwCar.calculateFee(2, DurationType.HOURS);
            PaymentStrategy bmwCarPaymentStrategy = getPaymentStrategy(paymentMethod);
            bmwCarPaymentStrategy.processPayment(bmwCarFee);
            parkinglot.vacateSpot(bmwParkingSpot, bmwCar);
        }

        scanner.close();
    }


    private static PaymentStrategy getPaymentStrategy(int paymentMethod){
              switch (paymentMethod) {
                case 1:
                    return new CreditCardPaymentStrategy();
                case 2:
                    return new UPIPaymentStrategy();    
              
                default:
                    System.out.println("Invalid choice!! Default to UPI Payments");
                    return new UPIPaymentStrategy();
              }     
        }
}

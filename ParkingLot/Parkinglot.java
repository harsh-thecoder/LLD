package ParkingLot;

import java.util.List;

public class Parkinglot {
    private List <ParkingSpot> parkingSpots;

    public Parkinglot(List<ParkingSpot> parkingSpots){
        this.parkingSpots = parkingSpots;
    }

    public ParkingSpot findAvailableSpot(String vehicleType){
        for(ParkingSpot spot : parkingSpots){
            if(!spot.isOccupied() && spot.getSpotType().equals(vehicleType)){
                return spot;
            }
        }

        return null;
    }

    public ParkingSpot parkVehicle(Vehicle vehicle){
        ParkingSpot spot = findAvailableSpot(vehicle.getVehicleType());
        if(spot == null){
            System.out.println("No slots available for the Parking");
            return null;
        }

        spot.parkVehicle(vehicle);
        System.out.println("Vehicle parked successfully in the spot : " + spot.getSpotNumber());
        return spot;
    }

    public void vacateSpot(ParkingSpot spot, Vehicle vehicle){
          if(spot != null  && spot.isOccupied() && spot.getVehicle().equals(vehicle)){
              spot.vacate();
              System.out.println("Vacated the spot with number " + spot.getSpotNumber());
          } else{
              System.out.println("Invalid operation!! Either spot is already vacant or vehicle doesn't match");
          }
    }
}

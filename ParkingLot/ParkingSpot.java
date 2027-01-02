package ParkingLot;

public abstract class ParkingSpot {
    private int spotNumber;
    private boolean isOccupied;
    private Vehicle vehicle;
    private String spotType;

    public ParkingSpot(int spotNumber,String spotType){
        this.spotNumber = spotNumber;
        this.spotType = spotType;
        this.isOccupied = false;
    }

    public boolean isOccupied(){
        return isOccupied;
    }

    public int getSpotNumber(){
        return spotNumber;
    }

    public Vehicle getVehicle(){
        return vehicle;
    }

    /*
        This is completely optional it is there to extend the separate parking logic depending
        on vehicles
    */
    public abstract boolean canParkVehicle(Vehicle vehicle);

    public void parkVehicle(Vehicle vehicle){
        if(isOccupied){
            throw new IllegalStateException("Spot is already occupied");
        }

        if(!canParkVehicle(vehicle)){
            throw new IllegalStateException("This place is not suitable for parking of : " 
            + vehicle.getVehicleType());
        }

        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    public void vacate(){
        if(!isOccupied){
            throw new IllegalStateException("Spot is already vacant");
        }

        this.vehicle = null;
        this.isOccupied = false;
    }

    public String getSpotType(){
        return spotType;
    }


}

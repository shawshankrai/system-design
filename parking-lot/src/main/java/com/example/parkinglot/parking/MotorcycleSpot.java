package main.java.com.example.parkinglot.parking;

import main.java.com.example.parkinglot.vehicle.Vehicle;

public class MotorcycleSpot extends ParkingSpot {

    public MotorcycleSpot(int spotNo) {
        super();
        this.setSpotId("M-" + spotNo);
        this.setFree(true);
    }

    @Override
    public boolean assignVehicle(Vehicle vechile) {
        if (this.isFree()) {
            this.setVehicle(vechile);
            this.setFree(false);
            return true;
        }
        return false;
    }

}

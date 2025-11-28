package main.java.com.example.parkinglot.parking;

import main.java.com.example.parkinglot.vehicle.Vehicle;

public class Compact extends ParkingSpot {

    public Compact(int spotId) {
        this.setSpotId("C-" + spotId);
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

package main.java.com.example.parkinglot.parking;

import main.java.com.example.parkinglot.vehicle.Vehicle;

public class Large extends ParkingSpot {

    public Large(int spotNo) {
        super();
        this.setSpotId("L-" + spotNo);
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

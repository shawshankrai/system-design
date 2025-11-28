package main.java.com.example.parkinglot.parking;

import main.java.com.example.parkinglot.vehicle.Vehicle;

public class Accessible extends ParkingSpot {

    public Accessible(int spotId) {
        this.setSpotId("A-" + spotId);
        this.setFree(true);
    }

    @Override
    public boolean assignVehicle(Vehicle vehicle) {
        // Logic to assign vehicle to accessible spot
        if (this.isFree()) {
            this.setVehicle(vehicle);
            this.setFree(false);
            return true;
        }
        return false;
    }

}

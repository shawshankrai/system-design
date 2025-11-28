package main.java.com.example.parkinglot.parking;

import main.java.com.example.parkinglot.vehicle.Vehicle;

public abstract class ParkingSpot {
    private String spotId;
    private boolean isFree;
    private Vehicle vehicle;

    public String getSpotId() {
        return spotId;
    }

    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }

    public boolean isFree() {
        return isFree;
    }

    public void setFree(boolean isFree) {
        this.isFree = isFree;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public abstract boolean assignVehicle(Vehicle vechile);

    public boolean removeVehicle() {
        return true;
    }

}

package main.java.com.example.parkinglot.parking;

import main.java.com.example.parkinglot.vehicle.Vehicle;

public class ParkingRate {
    private double hours;
    private double ratePerHour;

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    public double getRatePerHour() {
        return ratePerHour;
    }

    public void setRatePerHour(double ratePerHour) {
        this.ratePerHour = ratePerHour;
    }

    public double calculate(double duration, Vehicle vehicle, ParkingSpot parkingSpot) {
        // Implement rate calculation logic based on duration, vehicle type, and parking
        // spot
        return 0.0;
    }
}

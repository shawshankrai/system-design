package main.java.com.example.parkinglot.entryexit;

import main.java.com.example.parkinglot.ticket.ParkingTicket;
import main.java.com.example.parkinglot.vehicle.Vehicle;

public class Entrance {
    private String entranceId;

    public Entrance(String string) {
        // TODO Auto-generated constructor stub
    }

    public ParkingTicket getParkingTicket(Vehicle vehicle) {
        // Logic to generate and return a parking ticket for the vehicle
        return vehicle.getParkingTicket();
    }

    public String getEntranceId() {
        return entranceId;
    }

    public void setEntranceId(String entranceId) {
        this.entranceId = entranceId;
    }

}

package main.java.com.example.parkinglot.vehicle;

import main.java.com.example.parkinglot.ticket.ParkingTicket;

public class Motorcycle extends Vehicle {

    public Motorcycle(String licenseNo) {
        this.setLicenseNo(licenseNo);
    }

    @Override
    public void assignTicket(ParkingTicket ticket) {
        this.setParkingTicket(ticket);
    }

}

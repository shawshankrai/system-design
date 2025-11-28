package main.java.com.example.parkinglot.vehicle;

import main.java.com.example.parkinglot.ticket.ParkingTicket;

public class Truck extends Vehicle {

    public Truck(String licenseNo) {
        this.setLicenseNo(licenseNo);
    }

    @Override
    public void assignTicket(ParkingTicket ticket) {
        this.setParkingTicket(ticket);
    }

}

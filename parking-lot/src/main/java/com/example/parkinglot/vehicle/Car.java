package main.java.com.example.parkinglot.vehicle;

import main.java.com.example.parkinglot.ticket.ParkingTicket;

public class Car extends Vehicle {

    public Car(String licenseNo) {
        this.setLicenseNo(licenseNo);
    }

    @Override
    public void assignTicket(ParkingTicket ticket) {
        this.setParkingTicket(ticket);
    }

}

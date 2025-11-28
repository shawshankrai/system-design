package main.java.com.example.parkinglot.vehicle;

import main.java.com.example.parkinglot.ticket.ParkingTicket;

public abstract class Vehicle {
    private String licenseNo;
    private ParkingTicket parkingTicket;

    public String getLicenseNo() {
        return licenseNo;
    }

    public void setLicenseNo(String licenseNo) {
        this.licenseNo = licenseNo;
    }

    public ParkingTicket getParkingTicket() {
        return parkingTicket;
    }

    public void setParkingTicket(ParkingTicket parkingTicket) {
        this.parkingTicket = parkingTicket;
    }

    public abstract void assignTicket(ParkingTicket ticket);

}

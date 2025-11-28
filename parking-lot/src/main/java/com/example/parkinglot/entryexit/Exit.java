package main.java.com.example.parkinglot.entryexit;

import main.java.com.example.parkinglot.ticket.ParkingTicket;

public class Exit {
    private String exitId;

    public Exit(String string) {
        // TODO Auto-generated constructor stub
    }

    public String getExitId() {
        return exitId;
    }

    public void setExitId(String exitId) {
        this.exitId = exitId;
    }

    public boolean validateTicket(ParkingTicket ticket) {
        // Logic to process vehicle exit using the ticket ID
        return true; // Placeholder return value
    }
}

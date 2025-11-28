package main.java.com.example.parkinglot.parking;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import main.java.com.example.parkinglot.common.Address;
import main.java.com.example.parkinglot.entryexit.Entrance;
import main.java.com.example.parkinglot.entryexit.Exit;
import main.java.com.example.parkinglot.ticket.ParkingTicket;
import main.java.com.example.parkinglot.vehicle.Vehicle;

public class ParkingLot {
    private int id;
    private String name;
    private Address address;
    private ParkingRate parkingRate;

    private Map<String, Entrance> entrances;
    private Map<String, Exit> exits;
    private Map<String, ParkingSpot> spots = new HashMap<>();
    private Map<String, ParkingTicket> tickets;
    private List<DisplayBoard> displayBoards;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public ParkingRate getParkingRate() {
        return parkingRate;
    }

    public void setParkingRate(ParkingRate parkingRate) {
        this.parkingRate = parkingRate;
    }

    public Map<String, Entrance> getEntrances() {
        return entrances;
    }

    public void setEntrances(Map<String, Entrance> entrances) {
        this.entrances = entrances;
    }

    public Map<String, Exit> getExits() {
        return exits;
    }

    public void setExits(Map<String, Exit> exits) {
        this.exits = exits;
    }

    public Map<String, ParkingSpot> getSpots() {
        return spots;
    }

    public void setSpots(Map<String, ParkingSpot> spots) {
        this.spots = spots;
    }

    public Map<String, ParkingTicket> getTickets() {
        return tickets;
    }

    public void setTickets(Map<String, ParkingTicket> tickets) {
        this.tickets = tickets;
    }

    public List<DisplayBoard> getDisplayBoards() {
        return displayBoards;
    }

    public void setDisplayBoards(List<DisplayBoard> displayBoards) {
        this.displayBoards = displayBoards;
    }

    public static ParkingLot getParkingLot() {
        return parkingLot;
    }

    public static void setParkingLot(ParkingLot parkingLot) {
        ParkingLot.parkingLot = parkingLot;
    }

    // Singleton implementation
    private static ParkingLot parkingLot = null;

    private ParkingLot() {
        /* ... */ }

    public static class Holder {
        public static final ParkingLot PARKING_LOT_INSTANCE = new ParkingLot();
    }

    public boolean addEntrance(Entrance entrance) {
        /* ... */ return true;
    }

    public boolean addExit(Exit exit) {
        /* ... */ return true;
    }

    public boolean addParkingSpot(ParkingSpot spot) {
        spots.put(spot.getSpotId(), spot);
        return true;
    }

    public boolean addDisplayBoard(DisplayBoard board) {
        /* ... */ return true;
    }

    public ParkingTicket getParkingTicket(Vehicle vehicle) {
        /* ... */ return null;
    }

    public boolean isFull(ParkingSpot spotType) {
        /* ... */ return false;
    }

}
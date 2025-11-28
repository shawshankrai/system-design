package main.java.com.example.parkinglot.parking;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DisplayBoard {
    private String boardId;
    private Map<String, List<ParkingSpot>> parkingSpots = new HashMap<>();

    public DisplayBoard(String boardId) {
        this.boardId = boardId;
    }

    public String getBoardId() {
        return boardId;
    }

    public void setBoardId(String boardId) {
        this.boardId = boardId;
    }

    public Map<String, List<ParkingSpot>> getParkingSpots() {
        return parkingSpots;
    }

    public void addParkingSpots(String parkingSpotType, ParkingSpot parkingSpot) {
        parkingSpots.computeIfAbsent(parkingSpotType, k -> new ArrayList<ParkingSpot>()).add(parkingSpot);
    }

    public Map<String, Long> showFreeSpots() {
        return parkingSpots.entrySet().stream()
                .flatMap(entry -> entry.getValue().stream().filter(ParkingSpot::isFree)
                        .map(spot -> spot.getClass().getSimpleName()))
                .collect(Collectors.groupingBy(spotType -> spotType, Collectors.counting()));
    }

    public void update(Map<String, ParkingSpot> spots) {
        System.out.println("\n--- Updating Display Board: " + boardId + " ---");
        for (ParkingSpot spot : spots.values()) {
            addParkingSpots(spot.getClass().getSimpleName(), spot);
        }
    }
}

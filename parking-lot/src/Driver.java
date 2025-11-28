import main.java.com.example.parkinglot.entryexit.Entrance;
import main.java.com.example.parkinglot.entryexit.Exit;
import main.java.com.example.parkinglot.parking.Accessible;
import main.java.com.example.parkinglot.parking.Compact;
import main.java.com.example.parkinglot.parking.DisplayBoard;
import main.java.com.example.parkinglot.parking.Large;
import main.java.com.example.parkinglot.parking.MotorcycleSpot;
import main.java.com.example.parkinglot.parking.ParkingLot;
import main.java.com.example.parkinglot.ticket.ParkingTicket;
import main.java.com.example.parkinglot.vehicle.Car;
import main.java.com.example.parkinglot.vehicle.Motorcycle;
import main.java.com.example.parkinglot.vehicle.Truck;
import main.java.com.example.parkinglot.vehicle.Van;
import main.java.com.example.parkinglot.vehicle.Vehicle;

public class Driver {
    public static void main(String[] args) throws InterruptedException {
        // -------------- SYSTEM INITIALIZATION --------------
        System.out.println("\n====================== PARKING LOT SYSTEM DEMO ======================\n");

        ParkingLot lot = ParkingLot.Holder.PARKING_LOT_INSTANCE;
        lot.addParkingSpot(new Accessible(1));
        lot.addParkingSpot(new Compact(2));
        lot.addParkingSpot(new Large(3));
        lot.addParkingSpot(new MotorcycleSpot(4));

        DisplayBoard board = new DisplayBoard("id1");
        lot.addDisplayBoard(board);

        Entrance entrance = new Entrance("id1");
        Exit exit = new Exit("id1");

        // ----------------- SCENARIO 1: CUSTOMER ENTERS, PARKS -----------------
        System.out.println("\n→→→ SCENARIO 1: Customer enters and parks a car\n");

        Vehicle car = new Car("KA-01-HH-1234");
        System.out.println("-> Car " + car.getLicenseNo() + " arrives at entrance");
        ParkingTicket ticket1 = entrance.getParkingTicket(car);

        System.out.println("-> Updating display board after parking:");
        board.update(lot.getSpots());
        board.showFreeSpots();

        // ----------------- SCENARIO 2: CUSTOMER EXITS AND PAYS -----------------
        System.out.println("\n→→→ SCENARIO 2: Customer exits and pays\n");

        System.out.println("-> Car " + car.getLicenseNo() + " proceeds to exit panel");
        Thread.sleep(1500); // Simulate parking duration (1.5 sec)
        exit.validateTicket(ticket1);

        System.out.println("-> Updating display board after exit:");
        board.update(lot.getSpots());
        board.showFreeSpots();

        // --------- SCENARIO 3: FILLING LOT AND REJECTING ENTRY IF FULL ---------
        System.out.println("\n→→→ SCENARIO 3: Multiple customers attempt to enter; lot may become full\n");

        // Vehicles arriving
        Vehicle van = new Van("KA-01-HH-9999");
        Vehicle motorcycle = new Motorcycle("KA-02-XX-3333");
        Vehicle truck = new Truck("KA-04-AA-9998");
        Vehicle car2 = new Car("DL-09-YY-1234");

        System.out.println("-> Van " + van.getLicenseNo() + " arrives at entrance");
        ParkingTicket ticket2 = entrance.getParkingTicket(van);

        System.out.println("-> Motorcycle " + motorcycle.getLicenseNo() + " arrives at entrance");
        ParkingTicket ticket3 = entrance.getParkingTicket(motorcycle);

        System.out.println("-> Truck " + truck.getLicenseNo() + " arrives at entrance");
        ParkingTicket ticket4 = entrance.getParkingTicket(truck);

        System.out.println("-> Car " + car2.getLicenseNo() + " arrives at entrance");
        ParkingTicket ticket5 = entrance.getParkingTicket(car2);

        System.out.println("-> Updating display board after several parkings:");
        board.update(lot.getSpots());
        board.showFreeSpots();

        // Try to park another car (lot may now be full)
        Vehicle car3 = new Car("UP-01-CC-1001");
        System.out.println("-> Car " + car3.getLicenseNo() + " attempts to park (should be denied if lot is full):");
        ParkingTicket ticket6 = entrance.getParkingTicket(car3);

        board.update(lot.getSpots());
        board.showFreeSpots();

        System.out.println("\n====================== END OF DEMONSTRATION ======================\n");
    }
}
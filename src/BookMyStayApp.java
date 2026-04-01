/**
 * BookMyStayApp - UC12
 *
 * Use Case 12: Data Persistence & System Recovery
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.io.*;
import java.util.*;

class Reservation implements Serializable {
    String reservationId;
    String guestName;
    String roomType;

    public Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public void display() {
        System.out.println("ReservationID: " + reservationId + " | Guest: " + guestName + " | Room: " + roomType);
    }
}

class Inventory implements Serializable {
    Map<String, Integer> roomAvailability = new HashMap<>();

    public Inventory() {
        roomAvailability.put("Single Room", 10);
        roomAvailability.put("Double Room", 5);
        roomAvailability.put("Suite Room", 2);
    }

    public boolean allocateRoom(String roomType) {
        int available = roomAvailability.getOrDefault(roomType, 0);
        if (available > 0) {
            roomAvailability.put(roomType, available - 1);
            return true;
        }
        return false;
    }

    public void displayInventory() {
        System.out.println("\n=== Current Inventory ===");
        roomAvailability.forEach((k, v) -> System.out.println(k + ": " + v));
    }
}

class PersistenceService {
    private static final String FILE_NAME = "bookmyStayState.dat";

    public static void saveState(Inventory inventory, List<Reservation> reservations) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(inventory);
            oos.writeObject(reservations);
            System.out.println("State saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving state: " + e.getMessage());
        }
    }

    public static Object[] loadState() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return null;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            Inventory inventory = (Inventory) ois.readObject();
            List<Reservation> reservations = (List<Reservation>) ois.readObject();
            System.out.println("State restored successfully.");
            return new Object[]{inventory, reservations};
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading state: " + e.getMessage());
            return null;
        }
    }
}

public class BookMyStayAppUC12 {
    public static void main(String[] args) {
        Inventory inventory;
        List<Reservation> reservations;

        // Try to restore previous state
        Object[] state = PersistenceService.loadState();
        if (state != null) {
            inventory = (Inventory) state[0];
            reservations = (List<Reservation>) state[1];
        } else {
            inventory = new Inventory();
            reservations = new ArrayList<>();
        }

        // Sample booking
        Reservation r1 = new Reservation("R001", "Alice", "Single Room");
        if (inventory.allocateRoom(r1.roomType)) reservations.add(r1);

        Reservation r2 = new Reservation("R002", "Bob", "Suite Room");
        if (inventory.allocateRoom(r2.roomType)) reservations.add(r2);

        // Display current state
        inventory.displayInventory();
        System.out.println("\n=== Reservations ===");
        reservations.forEach(Reservation::display);

        // Save state before exit
        PersistenceService.saveState(inventory, reservations);
    }
}
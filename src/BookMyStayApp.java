/**
 * BookMyStayApp - UC4
 *
 * Use Case 4: Room Search & Availability Check
 *
 * Demonstrates safe read-only access to the centralized room inventory.
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.util.HashMap;
import java.util.Map;

public class BookMyStayAppUC4 {

    // Abstract Room class
    abstract static class Room {
        protected String name;
        protected int beds;
        protected double price;

        public Room(String name, int beds, double price) {
            this.name = name;
            this.beds = beds;
            this.price = price;
        }

        public abstract void displayInfo();
    }

    // Concrete room classes
    static class SingleRoom extends Room {
        public SingleRoom(double price) { super("Single Room", 1, price); }
        @Override
        public void displayInfo() { System.out.println(name + " | Beds: " + beds + " | Price: $" + price); }
    }

    static class DoubleRoom extends Room {
        public DoubleRoom(double price) { super("Double Room", 2, price); }
        @Override
        public void displayInfo() { System.out.println(name + " | Beds: " + beds + " | Price: $" + price); }
    }

    static class SuiteRoom extends Room {
        public SuiteRoom(double price) { super("Suite Room", 3, price); }
        @Override
        public void displayInfo() { System.out.println(name + " | Beds: " + beds + " | Price: $" + price); }
    }

    // Centralized Room Inventory
    static class RoomInventory {
        private final Map<String, Integer> inventory = new HashMap<>();

        public void registerRoom(String roomType, int count) {
            inventory.put(roomType, count);
        }

        public int getAvailability(String roomType) {
            return inventory.getOrDefault(roomType, 0);
        }

        public void displayInventory() {
            System.out.println("=== Room Inventory Snapshot ===");
            inventory.forEach((roomType, count) -> System.out.println(roomType + " available: " + count));
            System.out.println("===============================");
        }
    }

    // Search Service (read-only)
    static class SearchService {
        private final RoomInventory inventory;
        private final Room[] rooms;

        public SearchService(RoomInventory inventory, Room[] rooms) {
            this.inventory = inventory;
            this.rooms = rooms;
        }

        public void searchAvailableRooms() {
            System.out.println("=== Available Rooms ===");
            for (Room room : rooms) {
                int available = inventory.getAvailability(room.name);
                if (available > 0) {
                    room.displayInfo();
                    System.out.println("Available: " + available);
                    System.out.println("-------------------------");
                }
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        Room[] rooms = {
                new SingleRoom(50.0),
                new DoubleRoom(90.0),
                new SuiteRoom(150.0)
        };

        RoomInventory inventory = new RoomInventory();
        inventory.registerRoom("Single Room", 5);
        inventory.registerRoom("Double Room", 0); // unavailable
        inventory.registerRoom("Suite Room", 2);

        // Run search
        SearchService search = new SearchService(inventory, rooms);
        search.searchAvailableRooms();
    }
}
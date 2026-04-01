/**
 * BookMyStayApp - UC3
 *
 * Use Case 3: Centralized Room Inventory Management
 *
 * Demonstrates centralized inventory using HashMap for room availability.
 * Replaces scattered availability variables from UC2.
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.util.HashMap;
import java.util.Map;

public class BookMyStayAppUC3 {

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

        public void updateAvailability(String roomType, int count) {
            inventory.put(roomType, count);
        }

        public void displayInventory() {
            System.out.println("=== Room Inventory ===");
            inventory.forEach((roomType, count) -> System.out.println(roomType + " available: " + count));
            System.out.println("=====================");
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
        inventory.registerRoom("Double Room", 3);
        inventory.registerRoom("Suite Room", 2);

        System.out.println("=== BookMyStayApp - Room Details ===");
        for (Room room : rooms) {
            room.displayInfo();
            System.out.println("Available: " + inventory.getAvailability(room.name));
            System.out.println("-------------------------");
        }

        System.out.println("=== Full Inventory Snapshot ===");
        inventory.displayInventory();
    }
}git add .
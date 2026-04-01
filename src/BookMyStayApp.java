/**
 * BookMyStayApp - UC6
 *
 * Use Case 6: Reservation Confirmation & Room Allocation
 *
 * Confirms booking requests and assigns rooms safely, preventing double-booking.
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.util.*;

public class BookMyStayAppUC6 {

    // Reservation request
    static class Reservation {
        private final String guestName;
        private final String roomType;

        public Reservation(String guestName, String roomType) {
            this.guestName = guestName;
            this.roomType = roomType;
        }

        public String getGuestName() { return guestName; }
        public String getRoomType() { return roomType; }
    }

    // Inventory service maintaining availability
    static class RoomInventory {
        private final Map<String, Integer> inventory = new HashMap<>();

        public void registerRoom(String roomType, int count) {
            inventory.put(roomType, count);
        }

        public boolean isAvailable(String roomType) {
            return inventory.getOrDefault(roomType, 0) > 0;
        }

        public void decrement(String roomType) {
            inventory.put(roomType, inventory.get(roomType) - 1);
        }

        public void displayInventory() {
            System.out.println("=== Current Inventory ===");
            inventory.forEach((type, count) -> System.out.println(type + ": " + count + " available"));
            System.out.println("========================");
        }
    }

    // Booking service handling allocation
    static class BookingService {
        private final RoomInventory inventory;
        private final Queue<Reservation> requestQueue;
        private final Map<String, Set<String>> allocatedRooms = new HashMap<>();
        private int roomIdCounter = 1;

        public BookingService(RoomInventory inventory, Queue<Reservation> requestQueue) {
            this.inventory = inventory;
            this.requestQueue = requestQueue;
        }

        public void processBookings() {
            System.out.println("=== Processing Booking Requests ===");
            while (!requestQueue.isEmpty()) {
                Reservation r = requestQueue.poll();
                String roomType = r.getRoomType();
                if (inventory.isAvailable(roomType)) {
                    String roomId = generateRoomId(roomType);
                    allocatedRooms.computeIfAbsent(roomType, k -> new HashSet<>()).add(roomId);
                    inventory.decrement(roomType);
                    System.out.println("Reservation Confirmed: " + r.getGuestName() +
                            " assigned " + roomType + " (Room ID: " + roomId + ")");
                } else {
                    System.out.println("Reservation Failed: " + r.getGuestName() +
                            " requested " + roomType + " (Unavailable)");
                }
            }
            System.out.println("=== All Requests Processed ===\n");
        }

        private String generateRoomId(String roomType) {
            return roomType.substring(0, 2).toUpperCase() + String.format("%03d", roomIdCounter++);
        }

        public void displayAllocatedRooms() {
            System.out.println("=== Allocated Rooms ===");
            allocatedRooms.forEach((type, ids) -> System.out.println(type + ": " + ids));
            System.out.println("=======================");
        }
    }

    // Main method
    public static void main(String[] args) {
        RoomInventory inventory = new RoomInventory();
        inventory.registerRoom("Single Room", 2);
        inventory.registerRoom("Double Room", 1);
        inventory.registerRoom("Suite Room", 1);

        Queue<Reservation> requestQueue = new LinkedList<>();
        requestQueue.add(new Reservation("Alice", "Single Room"));
        requestQueue.add(new Reservation("Bob", "Double Room"));
        requestQueue.add(new Reservation("Charlie", "Single Room"));
        requestQueue.add(new Reservation("Diana", "Suite Room"));
        requestQueue.add(new Reservation("Eve", "Double Room")); // Should fail (only 1 double room)

        BookingService bookingService = new BookingService(inventory, requestQueue);
        bookingService.processBookings();
        bookingService.displayAllocatedRooms();
        inventory.displayInventory();
    }
}
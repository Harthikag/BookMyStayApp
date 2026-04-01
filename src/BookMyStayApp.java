/**
 * BookMyStayApp - UC10
 *
 * Use Case 10: Booking Cancellation & Inventory Rollback
 *
 * Demonstrates safe cancellation of bookings with inventory rollback.
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.util.*;

public class BookMyStayAppUC10 {

    static class Reservation {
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

    static class Inventory {
        private final Map<String, Integer> roomAvailability = new HashMap<>();
        private final Stack<String> releasedRooms = new Stack<>();

        public Inventory() {
            roomAvailability.put("Single Room", 10);
            roomAvailability.put("Double Room", 5);
            roomAvailability.put("Suite Room", 2);
        }

        public boolean allocateRoom(String roomType) {
            int available = roomAvailability.getOrDefault(roomType, 0);
            if (available > 0) {
                roomAvailability.put(roomType, available - 1);
                releasedRooms.push(roomType);
                return true;
            }
            return false;
        }

        public void rollbackLastAllocation() {
            if (!releasedRooms.isEmpty()) {
                String lastRoom = releasedRooms.pop();
                roomAvailability.put(lastRoom, roomAvailability.get(lastRoom) + 1);
                System.out.println("Rolled back: " + lastRoom + " inventory restored.");
            } else {
                System.out.println("No allocations to rollback.");
            }
        }

        public void displayInventory() {
            System.out.println("\n=== Current Inventory ===");
            roomAvailability.forEach((k, v) -> System.out.println(k + ": " + v));
        }
    }

    static class BookingHistory {
        private final List<Reservation> confirmedBookings = new ArrayList<>();

        public void add(Reservation r) {
            confirmedBookings.add(r);
            System.out.println("Reservation " + r.reservationId + " confirmed.");
        }

        public void cancel(String reservationId) {
            confirmedBookings.removeIf(r -> r.reservationId.equals(reservationId));
            System.out.println("Reservation " + reservationId + " cancelled.");
        }

        public void display() {
            System.out.println("\n=== Booking History ===");
            if (confirmedBookings.isEmpty()) {
                System.out.println("No active bookings.");
            } else {
                confirmedBookings.forEach(Reservation::display);
            }
        }
    }

    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        BookingHistory history = new BookingHistory();

        // Confirm some bookings
        Reservation r1 = new Reservation("R001", "Alice", "Single Room");
        if (inventory.allocateRoom(r1.roomType)) history.add(r1);

        Reservation r2 = new Reservation("R002", "Bob", "Suite Room");
        if (inventory.allocateRoom(r2.roomType)) history.add(r2);

        inventory.displayInventory();
        history.display();

        // Cancel a booking
        System.out.println("\nCancelling reservation R002...");
        history.cancel("R002");
        inventory.rollbackLastAllocation();

        inventory.displayInventory();
        history.display();
    }
}
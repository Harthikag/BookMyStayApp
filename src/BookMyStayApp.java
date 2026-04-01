/**
 * BookMyStayApp - UC11
 *
 * Use Case 11: Concurrent Booking Simulation (Thread Safety)
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.util.*;

public class BookMyStayAppUC11 {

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
        private final Map<String, Integer> roomAvailability = Collections.synchronizedMap(new HashMap<>());

        public Inventory() {
            roomAvailability.put("Single Room", 10);
            roomAvailability.put("Double Room", 5);
            roomAvailability.put("Suite Room", 2);
        }

        public synchronized boolean allocateRoom(String roomType) {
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

    static class BookingProcessor implements Runnable {
        private final Reservation reservation;
        private final Inventory inventory;

        public BookingProcessor(Reservation reservation, Inventory inventory) {
            this.reservation = reservation;
            this.inventory = inventory;
        }

        @Override
        public void run() {
            if (inventory.allocateRoom(reservation.roomType)) {
                System.out.println("Reservation confirmed for " + reservation.guestName + " (" + reservation.roomType + ")");
            } else {
                System.out.println("Failed to reserve " + reservation.roomType + " for " + reservation.guestName + ": Not available");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Inventory inventory = new Inventory();

        // Simulate multiple guests booking concurrently
        List<Thread> threads = new ArrayList<>();
        threads.add(new Thread(new BookingProcessor(new Reservation("R001", "Alice", "Single Room"), inventory)));
        threads.add(new Thread(new BookingProcessor(new Reservation("R002", "Bob", "Single Room"), inventory)));
        threads.add(new Thread(new BookingProcessor(new Reservation("R003", "Charlie", "Suite Room"), inventory)));
        threads.add(new Thread(new BookingProcessor(new Reservation("R004", "Diana", "Single Room"), inventory)));
        threads.add(new Thread(new BookingProcessor(new Reservation("R005", "Eve", "Double Room"), inventory)));

        // Start all threads
        threads.forEach(Thread::start);

        // Wait for all threads to finish
        for (Thread t : threads) t.join();

        inventory.displayInventory();
    }
}
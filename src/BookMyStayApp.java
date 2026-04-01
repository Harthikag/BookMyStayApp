/**
 * BookMyStayApp - UC5
 *
 * Use Case 5: Booking Request (First-Come-First-Served)
 *
 * Demonstrates collecting booking requests in a FIFO queue without modifying inventory yet.
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.util.LinkedList;
import java.util.Queue;

public class BookMyStayAppUC5 {

    // Reservation class representing a guest's booking request
    static class Reservation {
        private final String guestName;
        private final String roomType;

        public Reservation(String guestName, String roomType) {
            this.guestName = guestName;
            this.roomType = roomType;
        }

        public void displayReservation() {
            System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
        }
    }

    // BookingRequestQueue class managing the queue of reservations
    static class BookingRequestQueue {
        private final Queue<Reservation> queue = new LinkedList<>();

        public void addRequest(Reservation reservation) {
            queue.add(reservation);
            System.out.println("Booking request received for " + reservation.roomType + " by " + reservation.guestName);
        }

        public void processRequests() {
            System.out.println("\nProcessing Booking Requests (FIFO):");
            while (!queue.isEmpty()) {
                Reservation r = queue.poll(); // removes head of the queue
                r.displayReservation();
            }
            System.out.println("All requests processed.\n");
        }
    }

    // Main method
    public static void main(String[] args) {
        BookingRequestQueue requestQueue = new BookingRequestQueue();

        // Simulate incoming booking requests
        requestQueue.addRequest(new Reservation("Alice", "Single Room"));
        requestQueue.addRequest(new Reservation("Bob", "Double Room"));
        requestQueue.addRequest(new Reservation("Charlie", "Suite Room"));
        requestQueue.addRequest(new Reservation("Diana", "Single Room"));

        // Process all requests in order
        requestQueue.processRequests();
    }
}
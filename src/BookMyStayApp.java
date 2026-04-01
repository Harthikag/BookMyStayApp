/**
 * BookMyStayApp - UC8
 *
 * Use Case 8: Booking History & Reporting
 *
 * Demonstrates storing confirmed bookings and generating reports.
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.util.*;

public class BookMyStayAppUC8 {

    // Reservation class
    static class Reservation {
        private final String reservationId;
        private final String guestName;
        private final String roomType;

        public Reservation(String reservationId, String guestName, String roomType) {
            this.reservationId = reservationId;
            this.guestName = guestName;
            this.roomType = roomType;
        }

        public String getReservationId() { return reservationId; }
        public String getGuestName() { return guestName; }
        public String getRoomType() { return roomType; }

        public void display() {
            System.out.println("ReservationID: " + reservationId + " | Guest: " + guestName + " | Room: " + roomType);
        }
    }

    // BookingHistory to store confirmed reservations
    static class BookingHistory {
        private final List<Reservation> confirmedBookings = new ArrayList<>();

        public void addReservation(Reservation r) {
            confirmedBookings.add(r);
            System.out.println("Reservation " + r.getReservationId() + " added to history.");
        }

        public void displayAllReservations() {
            System.out.println("\n=== Booking History ===");
            if (confirmedBookings.isEmpty()) {
                System.out.println("No bookings yet.");
                return;
            }
            confirmedBookings.forEach(Reservation::display);
        }

        public void generateReport() {
            System.out.println("\n=== Booking Report ===");
            Map<String, Long> roomCount = new HashMap<>();
            for (Reservation r : confirmedBookings) {
                roomCount.put(r.getRoomType(), roomCount.getOrDefault(r.getRoomType(), 0L) + 1);
            }
            roomCount.forEach((room, count) -> System.out.println("Room Type: " + room + " | Bookings: " + count));
        }
    }

    public static void main(String[] args) {
        // Sample reservations
        Reservation r1 = new Reservation("R001", "Alice", "Single Room");
        Reservation r2 = new Reservation("R002", "Bob", "Double Room");
        Reservation r3 = new Reservation("R003", "Charlie", "Suite Room");

        BookingHistory history = new BookingHistory();

        // Confirm bookings and add to history
        history.addReservation(r1);
        history.addReservation(r2);
        history.addReservation(r3);

        // Display all reservations
        history.displayAllReservations();

        // Generate summary report
        history.generateReport();
    }
}
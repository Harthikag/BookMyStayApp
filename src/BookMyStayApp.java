/**
 * BookMyStayApp - UC9
 *
 * Use Case 9: Error Handling & Validation
 *
 * Demonstrates input validation and custom exception handling.
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.util.*;

public class BookMyStayAppUC9 {

    // Custom Exception for invalid bookings
    static class InvalidBookingException extends Exception {
        public InvalidBookingException(String message) {
            super(message);
        }
    }

    // Reservation class
    static class Reservation {
        private final String reservationId;
        private final String guestName;
        private final String roomType;

        public Reservation(String reservationId, String guestName, String roomType) throws InvalidBookingException {
            if (guestName == null || guestName.isEmpty())
                throw new InvalidBookingException("Guest name cannot be empty.");
            if (!Arrays.asList("Single Room", "Double Room", "Suite Room").contains(roomType))
                throw new InvalidBookingException("Invalid room type: " + roomType);

            this.reservationId = reservationId;
            this.guestName = guestName;
            this.roomType = roomType;
        }

        public void display() {
            System.out.println("ReservationID: " + reservationId + " | Guest: " + guestName + " | Room: " + roomType);
        }
    }

    // BookingHistory to track confirmed reservations
    static class BookingHistory {
        private final List<Reservation> confirmedBookings = new ArrayList<>();

        public void addReservation(Reservation r) {
            confirmedBookings.add(r);
            System.out.println("Reservation " + r.reservationId + " added to history.");
        }

        public void displayAllReservations() {
            System.out.println("\n=== Booking History ===");
            if (confirmedBookings.isEmpty()) {
                System.out.println("No bookings yet.");
                return;
            }
            confirmedBookings.forEach(Reservation::display);
        }
    }

    public static void main(String[] args) {
        BookingHistory history = new BookingHistory();

        try {
            // Valid reservation
            Reservation r1 = new Reservation("R001", "Alice", "Single Room");
            history.addReservation(r1);

            // Invalid reservation (invalid room type)
            Reservation r2 = new Reservation("R002", "Bob", "Triple Room");
            history.addReservation(r2);
        } catch (InvalidBookingException e) {
            System.err.println("Booking failed: " + e.getMessage());
        }

        try {
            // Invalid reservation (empty guest name)
            Reservation r3 = new Reservation("R003", "", "Suite Room");
            history.addReservation(r3);
        } catch (InvalidBookingException e) {
            System.err.println("Booking failed: " + e.getMessage());
        }

        // Display all successfully added reservations
        history.displayAllReservations();
    }
}
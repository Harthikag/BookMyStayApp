/**
 * BookMyStayApp - UC7
 *
 * Use Case 7: Add-On Service Selection
 *
 * Demonstrates adding optional services to existing reservations.
 *
 * Author: Harthika
 * Version: 1.0
 */
import java.util.*;

public class BookMyStayAppUC7 {

    // Reservation class with unique ID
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

    // Add-On Service class
    static class AddOnService {
        private final String serviceName;
        private final double cost;

        public AddOnService(String serviceName, double cost) {
            this.serviceName = serviceName;
            this.cost = cost;
        }

        public double getCost() { return cost; }
        public String getServiceName() { return serviceName; }
    }

    // Manager for services associated with reservations
    static class AddOnServiceManager {
        private final Map<String, List<AddOnService>> reservationServices = new HashMap<>();

        public void addService(String reservationId, AddOnService service) {
            reservationServices.computeIfAbsent(reservationId, k -> new ArrayList<>()).add(service);
            System.out.println("Added " + service.getServiceName() + " to Reservation " + reservationId);
        }

        public double calculateTotalCost(String reservationId) {
            return reservationServices.getOrDefault(reservationId, Collections.emptyList())
                    .stream().mapToDouble(AddOnService::getCost).sum();
        }

        public void displayServices(String reservationId) {
            List<AddOnService> services = reservationServices.get(reservationId);
            if (services == null || services.isEmpty()) {
                System.out.println("No add-on services for Reservation " + reservationId);
                return;
            }
            System.out.println("Add-On Services for Reservation " + reservationId + ":");
            services.forEach(s -> System.out.println("- " + s.getServiceName() + " ($" + s.getCost() + ")"));
            System.out.println("Total Add-On Cost: $" + calculateTotalCost(reservationId));
        }
    }

    public static void main(String[] args) {
        // Sample reservations
        Reservation r1 = new Reservation("R001", "Alice", "Single Room");
        Reservation r2 = new Reservation("R002", "Bob", "Double Room");

        // Sample add-on services
        AddOnService breakfast = new AddOnService("Breakfast", 15.0);
        AddOnService spa = new AddOnService("Spa", 50.0);
        AddOnService airport = new AddOnService("Airport Pickup", 30.0);

        AddOnServiceManager manager = new AddOnServiceManager();

        // Attach services to reservations
        manager.addService(r1.getReservationId(), breakfast);
        manager.addService(r1.getReservationId(), spa);
        manager.addService(r2.getReservationId(), airport);

        // Display reservation and services
        r1.display();
        manager.displayServices(r1.getReservationId());

        r2.display();
        manager.displayServices(r2.getReservationId());
    }
}
/**
 * BookMyStayApp - UC2
 *
 * Use Case 2: Basic Room Types & Static Availability
 *
 * Demonstrates object-oriented domain modeling with abstract classes, inheritance, and polymorphism.
 * Room availability is stored using simple static variables.
 *
 * Author: Harthika
 * Version: 1.0
 */
public class BookMyStayAppUC2 {

    // Abstract class representing a generic Room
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
        public void displayInfo() {
            System.out.println(name + " | Beds: " + beds + " | Price: $" + price);
        }
    }

    static class DoubleRoom extends Room {
        public DoubleRoom(double price) { super("Double Room", 2, price); }
        @Override
        public void displayInfo() {
            System.out.println(name + " | Beds: " + beds + " | Price: $" + price);
        }
    }

    static class SuiteRoom extends Room {
        public SuiteRoom(double price) { super("Suite Room", 3, price); }
        @Override
        public void displayInfo() {
            System.out.println(name + " | Beds: " + beds + " | Price: $" + price);
        }
    }

    // Static availability variables
    static int singleAvailable = 5;
    static int doubleAvailable = 3;
    static int suiteAvailable = 2;

    // Main method
    public static void main(String[] args) {
        Room[] rooms = {
                new SingleRoom(50.0),
                new DoubleRoom(90.0),
                new SuiteRoom(150.0)
        };

        System.out.println("=== BookMyStayApp - Room Availability ===");
        for (Room room : rooms) {
            room.displayInfo();
            if (room instanceof SingleRoom) System.out.println("Available: " + singleAvailable);
            else if (room instanceof DoubleRoom) System.out.println("Available: " + doubleAvailable);
            else if (room instanceof SuiteRoom) System.out.println("Available: " + suiteAvailable);
            System.out.println("-------------------------");
        }
    }
}
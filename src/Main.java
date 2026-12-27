public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot("AITU Central Parking", 4);

        ParkingSpot s1 = new ParkingSpot("A1", 1, 600.0);
        ParkingSpot s2 = new ParkingSpot("A2", 1); // вызовется второй конструктор (цена 500.0)
        ParkingSpot s3 = new ParkingSpot("B1", -1, 400.0);

        lot.addSpot(s1);
        lot.addSpot(s2);
        lot.addSpot(s3);

        System.out.println("=== Initial state ===");
        lot.printAll();

        System.out.println("\n=== Occupy & Calculate cost ===");
        System.out.println("Occupy A1: " + s1.occupy());
        System.out.println("Occupy A1 again: " + s1.occupy());
        System.out.println("Cost for 3 hours on A1: " + s1.calculateCost(3));
        System.out.println("Available spots: " + lot.countAvailableSpots());
        System.out.println("Average hourly rate: " + lot.averageHourlyRate());

        System.out.println("\n=== Search ===");
        System.out.println("Find by number 'a2': " + lot.findByNumber("a2"));
        System.out.println("Find by ID " + s3.getId() + ": " + lot.findById(s3.getId()));

        System.out.println("\n=== Release & Remove ===");
        System.out.println("Release A1: " + s1.release());
        System.out.println("Remove ID " + s2.getId() + ": " + lot.removeSpotById(s2.getId()));
        lot.printAll();

        System.out.println("\n=== Validation test ===");
        try {
            new ParkingSpot("   ", 1, -200.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid spot: " + e.getMessage());
        }
    }
}
public class ParkingSpotTest {
    public static void main(String[] args) {
        // Normal cases
        ParkingSpot s1 = new ParkingSpot("C1", 2, 700.0);
        check("Normal: spot fields saved", s1.getSpotNumber().equals("C1") && s1.getFloor() == 2 && s1.getHourlyRate() == 700.0);
        check("Normal: occupy and release", s1.occupy() && !s1.occupy() && s1.release());
        check("Normal: calculate cost for 4 hours", s1.calculateCost(4) == 2800.0);

        ParkingLot lot = new ParkingLot("Test Lot", 2);
        ParkingSpot s2 = new ParkingSpot("C2", 0);
        lot.addSpot(s1);
        lot.addSpot(s2);
        check("Normal: average rate", lot.averageHourlyRate() == 600.0);
        check("Normal: find by number", lot.findByNumber("c2") == s2);

        // Boundary cases
        ParkingSpot s3 = new ParkingSpot("C3", -3, 0.01);
        check("Boundary: add to full lot returns false", !lot.addSpot(s3));

        ParkingLot emptyLot = new ParkingLot("Empty Lot", 1);
        check("Boundary: empty lot average rate is 0.0", emptyLot.averageHourlyRate() == 0.0);
        check("Boundary: remove from empty lot returns false", !emptyLot.removeSpotById(999));

        // Invalid cases
        try {
            new ParkingSpot("", 1, 500.0);
            check("Invalid: empty spot number rejected", false);
        } catch (IllegalArgumentException e) {
            check("Invalid: empty spot number rejected", true);
        }

        try {
            new ParkingSpot(    "D1", 1, -10.0);
            check("Invalid: negative hourly rate rejected", false);
        } catch (IllegalArgumentException e) {
            check("Invalid: negative hourly rate rejected", true);
        }

        try {
            s1.calculateCost(0);
            check("Invalid: zero hours rejected", false);
        } catch (IllegalArgumentException e) {
            check("Invalid: zero hours rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
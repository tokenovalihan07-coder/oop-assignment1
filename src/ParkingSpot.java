public class ParkingSpot {
    private static int nextId = 1;

    private final int id;
    private String spotNumber;
    private int floor;
    private double hourlyRate;
    private boolean occupied;

    public ParkingSpot(String spotNumber, int floor, double hourlyRate) {
        this.id = nextId++;
        setSpotNumber(spotNumber);
        setFloor(floor);
        setHourlyRate(hourlyRate);
        this.occupied = false;
    }

    public ParkingSpot(String spotNumber, int floor) {
        this(spotNumber, floor, 500.0);
    }

    public int getId() {
        return id;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(String spotNumber) {
        if (spotNumber == null || spotNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Spot number cannot be empty");
        }
        this.spotNumber = spotNumber.trim();
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        if (floor < -3 || floor > 10) {
            throw new IllegalArgumentException("Floor must be between -3 and 10");
        }
        this.floor = floor;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate <= 0) {
            throw new IllegalArgumentException("Hourly rate must be positive");
        }
        this.hourlyRate = hourlyRate;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public boolean occupy() {
        if (occupied) {
            return false;
        }
        occupied = true;
        return true;
    }

    public boolean release() {
        if (!occupied) {
            return false;
        }
        occupied = false;
        return true;
    }

    public double calculateCost(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Hours must be positive");
        }
        return hours * hourlyRate;
    }

    @Override
    public String toString() {
        String status = occupied ? "OCCUPIED" : "FREE";
        return "Spot #" + id + " [" + spotNumber + "], Floor: " + floor
                + ", Rate: " + hourlyRate + "/h, Status: " + status;
    }
}

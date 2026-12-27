public class ParkingLot {
    private String name;
    private ParkingSpot[] spots;
    private int count;

    public ParkingLot(String name, int capacity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Parking lot name cannot be empty");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.name = name.trim();
        this.spots = new ParkingSpot[capacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return spots.length;
    }

    public boolean addSpot(ParkingSpot spot) {
        if (spot == null || count >= spots.length) {
            return false;
        }
        spots[count] = spot;
        count++;
        return true;
    }

    public boolean removeSpotById(int id) {
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    spots[j] = spots[j + 1];
                }
                spots[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public ParkingSpot findById(int id) {
        for (int i = 0; i < count; i++) {
            if (spots[i].getId() == id) {
                return spots[i];
            }
        }
        return null;
    }

    public ParkingSpot findByNumber(String spotNumber) {
        if (spotNumber == null) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            if (spots[i].getSpotNumber().equalsIgnoreCase(spotNumber.trim())) {
                return spots[i];
            }
        }
        return null;
    }

    public int countAvailableSpots() {
        int available = 0;
        for (int i = 0; i < count; i++) {
            if (!spots[i].isOccupied()) {
                available++;
            }
        }
        return available;
    }

    public double averageHourlyRate() {
        if (count == 0) {
            return 0.0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += spots[i].getHourlyRate();
        }
        return sum / count;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Parking lot \"" + name + "\" is empty.");
            return;
        }
        System.out.println("Parking lot: " + name + " (" + count + "/" + spots.length + ")");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + spots[i]);
        }
    }
}

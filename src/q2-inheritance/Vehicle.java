// Name: Princess Archer | ID: 22437810 | Q2
public class Vehicle {
    private final String registrationNumber; // Hidden from subclasses; fixed
    private final int capacity;           // Hidden from subclasses; fixed
    protected double baseFare;            // Accessible to subclasses
    protected static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() { return registrationNumber; } // Cannot be overridden
    public int getCapacity() { return capacity; }

    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}
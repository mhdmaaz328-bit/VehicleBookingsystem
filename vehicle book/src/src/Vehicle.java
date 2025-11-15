 package src;

public class Vehicle {
    private final int id;
    private final String type;      // Car, Van, Truck, etc.
    private final String make;
    private final String model;
    private final double dailyRate;
    private boolean booked;

    public Vehicle(int id, String type, String make, String model, double dailyRate) {
        this.id = id;
        this.type = type;
        this.make = make;
        this.model = model;
        this.dailyRate = dailyRate;
        this.booked = false;
    }

    // getters
    public int getId() { return id; }
    public String getType() { return type; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public double getDailyRate() { return dailyRate; }
    public boolean isBooked() { return booked; }

    public void setBooked(boolean booked) { this.booked = booked; }

    @Override
    public String toString() {
        return String.format("ID:%d | %s %s %s | $%.2f/day | %s",
                id, type, make, model, dailyRate, booked ? "BOOKED" : "AVAILABLE");
    }
}
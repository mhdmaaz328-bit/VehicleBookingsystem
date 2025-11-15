package src;

import java.time.LocalDate;

public class Booking {
    private final int bookingId;
    private final int vehicleId;
    private final String customerName;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final double totalAmount;

    public Booking(int bookingId, int vehicleId, String customerName,
                   LocalDate startDate, LocalDate endDate, double totalAmount) {
        this.bookingId = bookingId;
        this.vehicleId = vehicleId;
        this.customerName = customerName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalAmount = totalAmount;
    }

    // getters
    public int getBookingId() { return bookingId; }
    public int getVehicleId() { return vehicleId; }
    public String getCustomerName() { return customerName; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public double getTotalAmount() { return totalAmount; }

    @Override
    public String toString() {
        return String.format("Booking #%d | Vehicle %d | %s | %s → %s | $%.2f",
                bookingId, vehicleId, customerName,
                startDate, endDate, totalAmount);
    }
}
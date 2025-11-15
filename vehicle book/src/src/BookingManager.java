package src;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class BookingManager {
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private final AtomicInteger bookingIdGen = new AtomicInteger(1);

    public BookingManager() {
        // Seed some sample vehicles
        vehicles.add(new Vehicle(1, "Car", "Toyota", "Camry", 55.00));
        vehicles.add(new Vehicle(2, "Van", "Ford", "Transit", 85.00));
        vehicles.add(new Vehicle(3, "Truck", "Chevy", "Silverado", 120.00));
        vehicles.add(new Vehicle(4, "SUV", "Honda", "CR-V", 70.00));
    }

    public List<Vehicle> getAllVehicles() {
        return Collections.unmodifiableList(vehicles);
    }

    public Optional<Vehicle> findVehicle(int id) {
        return vehicles.stream().filter(v -> v.getId() == id).findFirst();
    }

    public List<Booking> getAllBookings() {
        return Collections.unmodifiableList(bookings);
    }

    /** Returns true if booking succeeded */
    public boolean bookVehicle(int vehicleId, String customer,
                               LocalDate start, LocalDate end) {
        Optional<Vehicle> opt = findVehicle(vehicleId);
        if (!opt.isPresent() || opt.get().isBooked()) return false;
        if (start.isAfter(end) || start.isBefore(LocalDate.now())) return false;

        Vehicle v = opt.get();
        long days = ChronoUnit.DAYS.between(start, end) + 1;
        double amount = days * v.getDailyRate();

        Booking b = new Booking(bookingIdGen.getAndIncrement(),
                vehicleId, customer, start, end, amount);
        bookings.add(b);
        v.setBooked(true);
        return true;
    }

    public boolean cancelBooking(int bookingId) {
        Optional<Booking> opt = bookings.stream()
                .filter(b -> b.getBookingId() == bookingId)
                .findFirst();
        if (!opt.isPresent()) return false;

        Booking b = opt.get();
        findVehicle(b.getVehicleId()).ifPresent(v -> v.setBooked(false));
        bookings.remove(b);
        return true;
    }
}
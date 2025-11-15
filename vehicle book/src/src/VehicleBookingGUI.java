package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class VehicleBookingGUI extends JFrame {
    private final BookingManager manager = new BookingManager();

    // UI components
    private JTable vehicleTable, bookingTable;
    private DefaultTableModel vehicleModel, bookingModel;
    private JTextField txtCustName, txtVehicleId, txtBookingId;
    private JSpinner spStart, spEnd;

    public VehicleBookingGUI() {
        setTitle("Vehicle Booking System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        initUI();
        refreshTables();
    }

    private void initUI() {
        JTabbedPane tabs = new JTabbedPane();

        // ---------- Vehicles Tab ----------
        JPanel vehiclePanel = new JPanel(new BorderLayout());

        String[] vCols = {"ID", "Type", "Make", "Model", "Rate/Day", "Status"};
        vehicleModel = new DefaultTableModel(vCols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        vehicleTable = new JTable(vehicleModel);
        vehiclePanel.add(new JScrollPane(vehicleTable), BorderLayout.CENTER);

        // ---------- Bookings Tab ----------
        JPanel bookingPanel = new JPanel(new BorderLayout());

        String[] bCols = {"Booking ID", "Vehicle ID", "Customer", "Start", "End", "Amount"};
        bookingModel = new DefaultTableModel(bCols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        bookingTable = new JTable(bookingModel);
        bookingPanel.add(new JScrollPane(bookingTable), BorderLayout.CENTER);

        // ---------- Booking Form ----------
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Customer Name:"), gbc);
        gbc.gridx = 1;
        txtCustName = new JTextField(15);
        formPanel.add(txtCustName, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Vehicle ID:"), gbc);
        gbc.gridx = 1;
        txtVehicleId = new JTextField(15);
        formPanel.add(txtVehicleId, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Start Date:"), gbc);
        gbc.gridx = 1;
        spStart = new JSpinner(new SpinnerDateModel());
        spStart.setEditor(new JSpinner.DateEditor(spStart, "yyyy-MM-dd"));
        formPanel.add(spStart, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("End Date:"), gbc);
        gbc.gridx = 1;
        spEnd = new JSpinner(new SpinnerDateModel());
        spEnd.setEditor(new JSpinner.DateEditor(spEnd, "yyyy-MM-dd"));
        formPanel.add(spEnd, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        JButton btnBook = new JButton("Book Vehicle");
        btnBook.addActionListener(e -> doBooking());
        formPanel.add(btnBook, gbc);

        // Cancel booking
        gbc.gridy = 5;
        JPanel cancelPanel = new JPanel();
        cancelPanel.add(new JLabel("Booking ID to cancel:"));
        txtBookingId = new JTextField(8);
        cancelPanel.add(txtBookingId);
        JButton btnCancel = new JButton("Cancel");
        btnCancel.addActionListener(e -> doCancel());
        cancelPanel.add(btnCancel);
        formPanel.add(cancelPanel, gbc);

        bookingPanel.add(formPanel, BorderLayout.SOUTH);

        tabs.addTab("Vehicles", vehiclePanel);
        tabs.addTab("Bookings", bookingPanel);

        add(tabs);
    }

    private void refreshTables() {
        // Vehicles
        vehicleModel.setRowCount(0);
        for (Vehicle v : manager.getAllVehicles()) {
            vehicleModel.addRow(new Object[]{
                    v.getId(), v.getType(), v.getMake(),
                    v.getModel(), v.getDailyRate(),
                    v.isBooked() ? "BOOKED" : "AVAILABLE"
            });
        }

        // Bookings
        bookingModel.setRowCount(0);
        for (Booking b : manager.getAllBookings()) {
            bookingModel.addRow(new Object[]{
                    b.getBookingId(), b.getVehicleId(),
                    b.getCustomerName(), b.getStartDate(),
                    b.getEndDate(), b.getTotalAmount()
            });
        }
    }

    private void doBooking() {
        try {
            String name = txtCustName.getText().trim();
            if (name.isEmpty()) throw new IllegalArgumentException("Customer name required");

            int vid = Integer.parseInt(txtVehicleId.getText().trim());
            LocalDate start = ((java.util.Date) spStart.getValue()).toInstant()
                    .atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            LocalDate end = ((java.util.Date) spEnd.getValue()).toInstant()
                    .atZone(java.time.ZoneId.systemDefault()).toLocalDate();

            boolean ok = manager.bookVehicle(vid, name, start, end);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Vehicle booked successfully!", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Cannot book – vehicle unavailable or invalid dates.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
            clearForm();
            refreshTables();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void doCancel() {
        try {
            int bid = Integer.parseInt(txtBookingId.getText().trim());
            boolean ok = manager.cancelBooking(bid);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Booking cancelled.", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Booking ID not found.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            txtBookingId.setText("");
            refreshTables();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid Booking ID.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        txtCustName.setText("");
        txtVehicleId.setText("");
        spStart.setValue(new java.util.Date());
        spEnd.setValue(new java.util.Date());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VehicleBookingGUI().setVisible(true));
    }
}
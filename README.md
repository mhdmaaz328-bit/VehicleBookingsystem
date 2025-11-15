1. INTRODUCTION
The Vehicle Booking System is a desktop-based application designed to simplify the process of vehicle rental management. In traditional systems, bookings are done manually, leading to errors, time delays, and difficulty in tracking availability. This project automates the entire workflow using Java and provides an intuitive graphical interface using Swing.
The application allows users to:
•	View all available and booked vehicles
•	Book a vehicle for a specific date range
•	Automatically calculate rental cost
•	Cancel bookings when required

2. OBJECTIVES
•	To develop a user-friendly vehicle rental application using Java.
•	To implement GUI using Java Swing framework.
•	To apply object-oriented programming principles.
•	To manage data using collections and perform CRUD-like operations.
•	To provide real-time feedback and validation to the user.

3. SYSTEM REQUIREMENTS
Software Requirements
•	Java Development Kit (JDK) 8 or higher
•	Any Java IDE (IntelliJ IDEA, Eclipse, NetBeans)
•	Operating System: Windows / Linux / macOS
Hardware Requirements
•	Processor: Intel i3 or above
•	RAM: 4 GB or more
•	Storage: 500 MB free space

4. TECHNOLOGIES USED
Technology	Purpose
Java SE	Core programming language
Swing	GUI components (JFrame, JTable, etc.)
java.time	Date handling (LocalDate)
Collections	In-memory storage (ArrayList)
Event Listeners	Handling button clicks & actions

5. SYSTEM DESIGN & ARCHITECTURE
Class Diagram (Key Classes)
Class	Description
Vehicle	Stores vehicle details (ID, type, make, rate)
Booking	Stores booking information
BookingManager	Business logic & data management
VehicleBookingGUI	Main GUI class with Swing components
Modules
1.	Vehicle Display Module
2.	Booking Creation Module
3.	Booking Cancellation Module
4.	Data Management Module
________________________________________
6. IMPLEMENTATION DETAILS
Four main Java classes were created:
1.	Vehicle.java – POJO class
2.	Booking.java – POJO class
3.	BookingManager.java – Core logic and data storage
4.	VehicleBookingGUI.java – Main GUI with two tabs
Sample vehicles are pre-loaded on startup. Bookings are stored in memory and refreshed instantly in JTables.

7. FEATURES & SCREENSHOTS
Feature List
•	View all vehicles with live status
•	Book vehicle with date range
•	Auto calculation of total amount
•	Cancel booking using Booking ID
•	Input validation & error messages
•	Clean tabbed interface

8. TESTING
Test Case	Expected Result	Status
Book available vehicle	Success message, status → BOOKED	Passed
Book already booked vehicle	Error message	Passed
Invalid date range	Error message	Passed
Cancel valid booking	Booking removed, vehicle available	Passed
Cancel invalid booking ID	Error message	Passed

9. FUTURE ENHANCEMENTS
•	Database integration using JDBC + MySQL
•	User login system (Admin & Customer)
•	Generate PDF invoice/receipt
•	Search and filter vehicles
•	Payment gateway integration
•	Email/SMS notification
•	Late return penalty system

10. CONCLUSION
The Vehicle Booking System has been successfully developed and tested. It fulfills all the defined objectives and provides a clean, responsive, and functional interface for managing vehicle rentals. The project enhanced understanding of Java Swing, OOP concepts, event handling, and software design principles.
This application can be used as a prototype for real-world car rental agencies and serves as an excellent learning project for Java desktop application development.

11. REFERENCES
1.	Oracle Java Documentation – https://docs.oracle.com/en/java/
2.	“Head First Java” – Kathy Sierra & Bert Bates
3.	Java Swing Tutorial – Oracle Official
4.	GeeksforGeeks – Java Swing Articles
5.	Baeldung – Java Date/Time API


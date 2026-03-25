package booksys.booking;

import booksys.restaurant.RestaurantTable;
import booksys.restaurant.RestaurantTableService;

import java.util.List;
import java.util.Scanner;

public class BookingConsoleUi {
    private final BookingService bookingService;
    private final RestaurantTableService restaurantTableService;
    private final Scanner scanner;

    public BookingConsoleUi(BookingService bookingService, RestaurantTableService restaurantTableService, Scanner scanner) {
        this.bookingService = bookingService;
        this.restaurantTableService = restaurantTableService;
        this.scanner = scanner;
    }

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            if (!scanner.hasNextLine()) {
                return;
            }
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        createBooking();
                        break;
                    case "2":
                        editBooking();
                        break;
                    case "3":
                        removeBooking();
                        break;
                    case "4":
                        listBookings();
                        break;
                    case "5":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("=== Customer Bookings ===");
        System.out.println("1. Create booking");
        System.out.println("2. Edit booking");
        System.out.println("3. Remove booking");
        System.out.println("4. List bookings");
        System.out.println("5. Back");
        System.out.print("Choose an option: ");
    }

    private void createBooking() {
        showTables();

        System.out.print("Customer name: ");
        String customerName = scanner.nextLine();

        System.out.print("Customer phone: ");
        String customerPhone = scanner.nextLine();

        System.out.print("Customer email (optional): ");
        String customerEmail = scanner.nextLine();

        System.out.print("Booking date (YYYY-MM-DD): ");
        String bookingDate = scanner.nextLine();

        System.out.print("Booking time (HH:MM): ");
        String bookingTime = scanner.nextLine();

        System.out.print("Party size: ");
        int partySize = readInt();

        System.out.print("Table ID: ");
        int tableId = readInt();

        System.out.print("Notes (optional): ");
        String notes = scanner.nextLine();

        bookingService.addBooking(customerName, customerPhone, customerEmail, bookingDate, bookingTime, partySize, tableId, notes);
        System.out.println("Booking created successfully.");
    }

    private void editBooking() {
        listBookings();
        System.out.print("Enter booking ID to edit: ");
        int bookingId = readInt();

        Booking booking = bookingService.getBookingById(bookingId);
        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        showTables();

        System.out.print("Customer name (" + booking.getCustomerName() + "): ");
        String customerName = scanner.nextLine();

        System.out.print("Customer phone (" + booking.getCustomerPhone() + "): ");
        String customerPhone = scanner.nextLine();

        System.out.print("Customer email (" + booking.getCustomerEmail() + "): ");
        String customerEmail = scanner.nextLine();

        System.out.print("Booking date (" + booking.getBookingDate() + "): ");
        String bookingDate = scanner.nextLine();

        System.out.print("Booking time (" + booking.getBookingTime() + "): ");
        String bookingTime = scanner.nextLine();

        System.out.print("Party size (" + booking.getPartySize() + "): ");
        String partySizeInput = scanner.nextLine().trim();

        System.out.print("Table ID (" + booking.getTableId() + "): ");
        String tableIdInput = scanner.nextLine().trim();

        System.out.print("Notes (" + booking.getNotes() + "): ");
        String notes = scanner.nextLine();

        String updatedName = customerName.isBlank() ? booking.getCustomerName() : customerName;
        String updatedPhone = customerPhone.isBlank() ? booking.getCustomerPhone() : customerPhone;
        String updatedEmail = customerEmail.isBlank() ? booking.getCustomerEmail() : customerEmail;
        String updatedDate = bookingDate.isBlank() ? booking.getBookingDate() : bookingDate;
        String updatedTime = bookingTime.isBlank() ? booking.getBookingTime() : bookingTime;
        int updatedPartySize = partySizeInput.isBlank() ? booking.getPartySize() : parseInt(partySizeInput, "party size");
        int updatedTableId = tableIdInput.isBlank() ? booking.getTableId() : parseInt(tableIdInput, "table ID");
        String updatedNotes = notes.isBlank() ? booking.getNotes() : notes;

        boolean updated = bookingService.updateBooking(bookingId, updatedName, updatedPhone, updatedEmail, updatedDate, updatedTime, updatedPartySize, updatedTableId, updatedNotes);
        System.out.println(updated ? "Booking updated successfully." : "Booking update failed.");
    }

    private void removeBooking() {
        listBookings();
        System.out.print("Enter booking ID to remove: ");
        int bookingId = readInt();
        boolean removed = bookingService.deleteBooking(bookingId);
        System.out.println(removed ? "Booking removed successfully." : "Booking not found.");
    }

    private void listBookings() {
        List<Booking> bookings = bookingService.getAllBookings();

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }

    private void showTables() {
        List<RestaurantTable> tables = restaurantTableService.getAllTables();
        if (tables.isEmpty()) {
            throw new IllegalStateException("No restaurant tables found. Add a table before creating bookings.");
        }

        System.out.println("Available tables:");
        for (RestaurantTable table : tables) {
            System.out.println(table);
        }
    }

    private int readInt() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private int parseInt(String value, String fieldName) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid " + fieldName + ".");
        }
    }
}

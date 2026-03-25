package booksys.reports;

import booksys.booking.Booking;

import java.util.List;
import java.util.Scanner;

public class ReportsConsoleUi {
    private final ReportsService reportsService;
    private final Scanner scanner;

    public ReportsConsoleUi(ReportsService reportsService, Scanner scanner) {
        this.reportsService = reportsService;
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
                        showBookingsByDate();
                        break;
                    case "2":
                        showBusiestDays();
                        break;
                    case "3":
                        showEmployeeShiftTotals();
                        break;
                    case "4":
                        showAbsenceCounts();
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
        System.out.println("=== Reports ===");
        System.out.println("1. Bookings by date");
        System.out.println("2. Busiest days");
        System.out.println("3. Employee shift totals");
        System.out.println("4. Absence count");
        System.out.println("5. Back");
        System.out.print("Choose an option: ");
    }

    private void showBookingsByDate() {
        System.out.print("Enter booking date (YYYY-MM-DD): ");
        String bookingDate = scanner.nextLine();
        List<Booking> bookings = reportsService.getBookingsByDate(bookingDate);

        if (bookings.isEmpty()) {
            System.out.println("No bookings found for that date.");
            return;
        }

        for (Booking booking : bookings) {
            System.out.println("- " + booking.getBookingTime() + " | " + booking.getCustomerName() + " | Party " + booking.getPartySize() + " | Table " + booking.getTableName());
        }
    }

    private void showBusiestDays() {
        List<BusiestDayReportItem> items = reportsService.getBusiestDays();

        if (items.isEmpty()) {
            System.out.println("No booking data found.");
            return;
        }

        for (BusiestDayReportItem item : items) {
            System.out.println("- " + item.getBookingDate() + " | " + item.getBookingCount() + " bookings");
        }
    }

    private void showEmployeeShiftTotals() {
        List<EmployeeShiftTotalReportItem> items = reportsService.getEmployeeShiftTotals();

        if (items.isEmpty()) {
            System.out.println("No shift data found.");
            return;
        }

        for (EmployeeShiftTotalReportItem item : items) {
            System.out.println("- " + item.getEmployeeName() + " | Shifts: " + item.getShiftCount() + " | Break minutes: " + item.getTotalBreakMinutes());
        }
    }

    private void showAbsenceCounts() {
        List<AbsenceCountReportItem> items = reportsService.getAbsenceCounts();

        if (items.isEmpty()) {
            System.out.println("No absence data found.");
            return;
        }

        for (AbsenceCountReportItem item : items) {
            System.out.println("- " + item.getEmployeeName() + " | Absences: " + item.getAbsenceCount());
        }
    }
}

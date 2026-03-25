package booksys.dashboard;

import booksys.absence.Absence;
import booksys.booking.Booking;
import booksys.shift.Shift;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class DashboardConsoleUi {
    private final DashboardService dashboardService;
    private final Scanner scanner;

    public DashboardConsoleUi(DashboardService dashboardService, Scanner scanner) {
        this.dashboardService = dashboardService;
        this.scanner = scanner;
    }

    public void show() {
        LocalDate today = LocalDate.now();
        DashboardSummary summary = dashboardService.getSummary();
        List<Booking> todaysBookings = dashboardService.getTodaysBookings();
        List<Shift> todaysShifts = dashboardService.getTodaysShifts();
        List<Absence> upcomingAbsences = dashboardService.getUpcomingAbsences();

        System.out.println("=== Dashboard ===");
        System.out.println("Today: " + today);
        System.out.println();

        System.out.println("Quick Totals");
        System.out.println("- Employees: " + summary.getTotalEmployees());
        System.out.println("- Restaurant tables: " + summary.getTotalTables());
        System.out.println("- Total bookings: " + summary.getTotalBookings());
        System.out.println("- Total shifts: " + summary.getTotalShifts());
        System.out.println("- Total absences: " + summary.getTotalAbsences());
        System.out.println();

        System.out.println("Today's Bookings (" + summary.getTodaysBookings() + ")");
        if (todaysBookings.isEmpty()) {
            System.out.println("- None");
        } else {
            for (Booking booking : todaysBookings) {
                System.out.println("- " + booking.getBookingTime() + " | " + booking.getCustomerName() + " | Party " + booking.getPartySize() + " | Table " + booking.getTableName());
            }
        }
        System.out.println();

        System.out.println("Today's Staff on Shift (" + summary.getTodaysShifts() + ")");
        if (todaysShifts.isEmpty()) {
            System.out.println("- None");
        } else {
            for (Shift shift : todaysShifts) {
                System.out.println("- " + shift.getEmployeeName() + " | " + shift.getStartTime() + " - " + shift.getEndTime() + " | Break " + shift.getBreakMinutes() + " mins");
            }
        }
        System.out.println();

        System.out.println("Upcoming Absences (" + summary.getUpcomingAbsences() + ")");
        if (upcomingAbsences.isEmpty()) {
            System.out.println("- None");
        } else {
            for (Absence absence : upcomingAbsences) {
                System.out.println("- " + absence.getAbsenceDate() + " | " + absence.getEmployeeName() + " | " + absence.getAbsenceType());
            }
        }
        System.out.println();

        System.out.print("Press Enter to return to the main menu...");
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }
}

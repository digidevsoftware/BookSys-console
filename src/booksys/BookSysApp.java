package booksys;

import booksys.absence.AbsenceConsoleUi;
import booksys.absence.AbsenceDao;
import booksys.absence.AbsenceService;
import booksys.booking.BookingConsoleUi;
import booksys.booking.BookingDao;
import booksys.booking.BookingService;
import booksys.dashboard.DashboardConsoleUi;
import booksys.dashboard.DashboardService;
import booksys.db.DatabaseManager;
import booksys.db.SQLiteConnector;
import booksys.employee.EmployeeConsoleUi;
import booksys.employee.EmployeeDao;
import booksys.employee.EmployeeService;
import booksys.reports.ReportsConsoleUi;
import booksys.reports.ReportsService;
import booksys.restaurant.RestaurantTableConsoleUi;
import booksys.restaurant.RestaurantTableDao;
import booksys.restaurant.RestaurantTableService;
import booksys.shift.ShiftConsoleUi;
import booksys.shift.ShiftDao;
import booksys.shift.ShiftService;

import java.util.Scanner;

public class BookSysApp {
    public static void main(String[] args) {
        SQLiteConnector connector = new SQLiteConnector();
        DatabaseManager databaseManager = new DatabaseManager(connector);
        databaseManager.initialize();

        EmployeeDao employeeDao = new EmployeeDao(connector);
        EmployeeService employeeService = new EmployeeService(employeeDao);

        AbsenceDao absenceDao = new AbsenceDao(connector);
        AbsenceService absenceService = new AbsenceService(absenceDao, employeeService);

        ShiftDao shiftDao = new ShiftDao(connector);
        ShiftService shiftService = new ShiftService(shiftDao, employeeService, absenceService);

        RestaurantTableDao restaurantTableDao = new RestaurantTableDao(connector);
        RestaurantTableService restaurantTableService = new RestaurantTableService(restaurantTableDao);

        BookingDao bookingDao = new BookingDao(connector);
        BookingService bookingService = new BookingService(bookingDao, restaurantTableService);

        DashboardService dashboardService = new DashboardService(bookingDao, shiftDao, absenceDao, employeeDao, restaurantTableDao);
        ReportsService reportsService = new ReportsService(bookingDao, shiftDao, absenceDao);

        Scanner scanner = new Scanner(System.in);
        DashboardConsoleUi dashboardConsoleUi = new DashboardConsoleUi(dashboardService, scanner);
        EmployeeConsoleUi employeeConsoleUi = new EmployeeConsoleUi(employeeService, scanner);
        ShiftConsoleUi shiftConsoleUi = new ShiftConsoleUi(shiftService, employeeService, scanner);
        AbsenceConsoleUi absenceConsoleUi = new AbsenceConsoleUi(absenceService, employeeService, scanner);
        RestaurantTableConsoleUi restaurantTableConsoleUi = new RestaurantTableConsoleUi(restaurantTableService, scanner);
        BookingConsoleUi bookingConsoleUi = new BookingConsoleUi(bookingService, restaurantTableService, scanner);
        ReportsConsoleUi reportsConsoleUi = new ReportsConsoleUi(reportsService, scanner);

        startMainMenu(scanner, dashboardConsoleUi, employeeConsoleUi, shiftConsoleUi, absenceConsoleUi, restaurantTableConsoleUi, bookingConsoleUi, reportsConsoleUi);
    }

    private static void startMainMenu(Scanner scanner, DashboardConsoleUi dashboardConsoleUi, EmployeeConsoleUi employeeConsoleUi, ShiftConsoleUi shiftConsoleUi, AbsenceConsoleUi absenceConsoleUi, RestaurantTableConsoleUi restaurantTableConsoleUi, BookingConsoleUi bookingConsoleUi, ReportsConsoleUi reportsConsoleUi) {
        boolean running = true;

        while (running) {
            System.out.println("=== BookSys Main Menu ===");
            System.out.println("1. Dashboard");
            System.out.println("2. Employee management");
            System.out.println("3. Shift scheduling");
            System.out.println("4. Absence management");
            System.out.println("5. Restaurant tables");
            System.out.println("6. Customer bookings");
            System.out.println("7. Reports");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextLine()) {
                System.out.println("Input ended. Exiting BookSys.");
                return;
            }

            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1":
                    dashboardConsoleUi.show();
                    break;
                case "2":
                    employeeConsoleUi.start();
                    break;
                case "3":
                    shiftConsoleUi.start();
                    break;
                case "4":
                    absenceConsoleUi.start();
                    break;
                case "5":
                    restaurantTableConsoleUi.start();
                    break;
                case "6":
                    bookingConsoleUi.start();
                    break;
                case "7":
                    reportsConsoleUi.start();
                    break;
                case "8":
                    running = false;
                    System.out.println("Exiting BookSys.");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    System.out.println();
            }
        }
    }
}

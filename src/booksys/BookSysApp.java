package booksys;

import booksys.absence.AbsenceConsoleUi;
import booksys.absence.AbsenceDao;
import booksys.absence.AbsenceService;
import booksys.db.DatabaseManager;
import booksys.db.SQLiteConnector;
import booksys.employee.EmployeeConsoleUi;
import booksys.employee.EmployeeDao;
import booksys.employee.EmployeeService;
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

        Scanner scanner = new Scanner(System.in);
        EmployeeConsoleUi employeeConsoleUi = new EmployeeConsoleUi(employeeService, scanner);
        ShiftConsoleUi shiftConsoleUi = new ShiftConsoleUi(shiftService, employeeService, scanner);
        AbsenceConsoleUi absenceConsoleUi = new AbsenceConsoleUi(absenceService, employeeService, scanner);

        startMainMenu(scanner, employeeConsoleUi, shiftConsoleUi, absenceConsoleUi);
    }

    private static void startMainMenu(Scanner scanner, EmployeeConsoleUi employeeConsoleUi, ShiftConsoleUi shiftConsoleUi, AbsenceConsoleUi absenceConsoleUi) {
        boolean running = true;

        while (running) {
            System.out.println("=== BookSys Main Menu ===");
            System.out.println("1. Employee management");
            System.out.println("2. Shift scheduling");
            System.out.println("3. Absence management");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextLine()) {
                System.out.println("Input ended. Exiting BookSys.");
                return;
            }

            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {
                case "1":
                    employeeConsoleUi.start();
                    break;
                case "2":
                    shiftConsoleUi.start();
                    break;
                case "3":
                    absenceConsoleUi.start();
                    break;
                case "4":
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

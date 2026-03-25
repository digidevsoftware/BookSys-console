package booksys.shift;

import booksys.employee.Employee;
import booksys.employee.EmployeeService;

import java.util.List;
import java.util.Scanner;

public class ShiftConsoleUi {
    private final ShiftService shiftService;
    private final EmployeeService employeeService;
    private final Scanner scanner;

    public ShiftConsoleUi(ShiftService shiftService, EmployeeService employeeService, Scanner scanner) {
        this.shiftService = shiftService;
        this.employeeService = employeeService;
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
                        createShift();
                        break;
                    case "2":
                        editShift();
                        break;
                    case "3":
                        removeShift();
                        break;
                    case "4":
                        listShifts();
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
        System.out.println("=== Shift Scheduling ===");
        System.out.println("1. Create shift");
        System.out.println("2. Edit shift");
        System.out.println("3. Remove shift");
        System.out.println("4. List shifts");
        System.out.println("5. Back");
        System.out.print("Choose an option: ");
    }

    private void createShift() {
        showEmployees();
        System.out.print("Employee ID: ");
        int employeeId = readInt();

        System.out.print("Shift date (YYYY-MM-DD): ");
        String shiftDate = scanner.nextLine();

        System.out.print("Start time (HH:MM): ");
        String startTime = scanner.nextLine();

        System.out.print("End time (HH:MM): ");
        String endTime = scanner.nextLine();

        System.out.print("Break minutes: ");
        int breakMinutes = readInt();

        shiftService.addShift(employeeId, shiftDate, startTime, endTime, breakMinutes);
        System.out.println("Shift created successfully.");
    }

    private void editShift() {
        listShifts();
        System.out.print("Enter shift ID to edit: ");
        int shiftId = readInt();

        Shift shift = shiftService.getShiftById(shiftId);
        if (shift == null) {
            System.out.println("Shift not found.");
            return;
        }

        showEmployees();
        System.out.print("Employee ID (" + shift.getEmployeeId() + "): ");
        String employeeInput = scanner.nextLine().trim();

        System.out.print("Shift date (" + shift.getShiftDate() + "): ");
        String shiftDate = scanner.nextLine();

        System.out.print("Start time (" + shift.getStartTime() + "): ");
        String startTime = scanner.nextLine();

        System.out.print("End time (" + shift.getEndTime() + "): ");
        String endTime = scanner.nextLine();

        System.out.print("Break minutes (" + shift.getBreakMinutes() + "): ");
        String breakInput = scanner.nextLine().trim();

        int updatedEmployeeId = employeeInput.isBlank() ? shift.getEmployeeId() : parseInt(employeeInput, "employee ID");
        String updatedDate = shiftDate.isBlank() ? shift.getShiftDate() : shiftDate;
        String updatedStart = startTime.isBlank() ? shift.getStartTime() : startTime;
        String updatedEnd = endTime.isBlank() ? shift.getEndTime() : endTime;
        int updatedBreak = breakInput.isBlank() ? shift.getBreakMinutes() : parseInt(breakInput, "break minutes");

        boolean updated = shiftService.updateShift(shiftId, updatedEmployeeId, updatedDate, updatedStart, updatedEnd, updatedBreak);
        System.out.println(updated ? "Shift updated successfully." : "Shift update failed.");
    }

    private void removeShift() {
        listShifts();
        System.out.print("Enter shift ID to remove: ");
        int shiftId = readInt();
        boolean removed = shiftService.deleteShift(shiftId);
        System.out.println(removed ? "Shift removed successfully." : "Shift not found.");
    }

    private void listShifts() {
        List<Shift> shifts = shiftService.getAllShifts();

        if (shifts.isEmpty()) {
            System.out.println("No shifts found.");
            return;
        }

        for (Shift shift : shifts) {
            System.out.println(shift);
        }
    }

    private void showEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        if (employees.isEmpty()) {
            throw new IllegalStateException("No employees found. Add an employee before creating shifts.");
        }

        System.out.println("Available employees:");
        for (Employee employee : employees) {
            System.out.println(employee);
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

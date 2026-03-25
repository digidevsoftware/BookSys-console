package booksys.absence;

import booksys.employee.Employee;
import booksys.employee.EmployeeService;

import java.util.List;
import java.util.Scanner;

public class AbsenceConsoleUi {
    private final AbsenceService absenceService;
    private final EmployeeService employeeService;
    private final Scanner scanner;

    public AbsenceConsoleUi(AbsenceService absenceService, EmployeeService employeeService, Scanner scanner) {
        this.absenceService = absenceService;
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
                        markAbsence();
                        break;
                    case "2":
                        editAbsence();
                        break;
                    case "3":
                        removeAbsence();
                        break;
                    case "4":
                        listAbsences();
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
        System.out.println("=== Absence Management ===");
        System.out.println("1. Mark employee absent");
        System.out.println("2. Edit absence");
        System.out.println("3. Remove absence");
        System.out.println("4. List absences");
        System.out.println("5. Back");
        System.out.print("Choose an option: ");
    }

    private void markAbsence() {
        showEmployees();
        System.out.print("Employee ID: ");
        int employeeId = readInt();

        System.out.print("Absence date (YYYY-MM-DD): ");
        String absenceDate = scanner.nextLine();

        System.out.print("Absence type (holiday/sickness): ");
        String absenceType = scanner.nextLine();

        System.out.print("Note (optional): ");
        String note = scanner.nextLine();

        absenceService.addAbsence(employeeId, absenceDate, absenceType, note);
        System.out.println("Absence recorded successfully.");
    }

    private void editAbsence() {
        listAbsences();
        System.out.print("Enter absence ID to edit: ");
        int absenceId = readInt();

        Absence absence = absenceService.getAbsenceById(absenceId);
        if (absence == null) {
            System.out.println("Absence not found.");
            return;
        }

        showEmployees();
        System.out.print("Employee ID (" + absence.getEmployeeId() + "): ");
        String employeeInput = scanner.nextLine().trim();

        System.out.print("Absence date (" + absence.getAbsenceDate() + "): ");
        String absenceDate = scanner.nextLine();

        System.out.print("Absence type (" + absence.getAbsenceType() + "): ");
        String absenceType = scanner.nextLine();

        System.out.print("Note (" + absence.getNote() + "): ");
        String note = scanner.nextLine();

        int updatedEmployeeId = employeeInput.isBlank() ? absence.getEmployeeId() : parseInt(employeeInput, "employee ID");
        String updatedDate = absenceDate.isBlank() ? absence.getAbsenceDate() : absenceDate;
        String updatedType = absenceType.isBlank() ? absence.getAbsenceType() : absenceType;
        String updatedNote = note.isBlank() ? absence.getNote() : note;

        boolean updated = absenceService.updateAbsence(absenceId, updatedEmployeeId, updatedDate, updatedType, updatedNote);
        System.out.println(updated ? "Absence updated successfully." : "Absence update failed.");
    }

    private void removeAbsence() {
        listAbsences();
        System.out.print("Enter absence ID to remove: ");
        int absenceId = readInt();
        boolean removed = absenceService.deleteAbsence(absenceId);
        System.out.println(removed ? "Absence removed successfully." : "Absence not found.");
    }

    private void listAbsences() {
        List<Absence> absences = absenceService.getAllAbsences();

        if (absences.isEmpty()) {
            System.out.println("No absences found.");
            return;
        }

        for (Absence absence : absences) {
            System.out.println(absence);
        }
    }

    private void showEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        if (employees.isEmpty()) {
            throw new IllegalStateException("No employees found. Add an employee before recording absences.");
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

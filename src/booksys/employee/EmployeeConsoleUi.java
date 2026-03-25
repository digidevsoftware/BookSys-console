package booksys.employee;

import java.util.List;
import java.util.Scanner;

public class EmployeeConsoleUi {
    private final EmployeeService employeeService;
    private final Scanner scanner;

    public EmployeeConsoleUi(EmployeeService employeeService, Scanner scanner) {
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
                        addEmployee();
                        break;
                    case "2":
                        editEmployee();
                        break;
                    case "3":
                        removeEmployee();
                        break;
                    case "4":
                        listEmployees();
                        break;
                    case "5":
                        running = false;
                        System.out.println("Returning to main menu.");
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
        System.out.println("=== BookSys Employee Management ===");
        System.out.println("1. Add employee");
        System.out.println("2. Edit employee");
        System.out.println("3. Remove employee");
        System.out.println("4. List employees");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }

    private void addEmployee() {
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        System.out.print("Role: ");
        String role = scanner.nextLine();

        boolean active = readActiveStatus();

        employeeService.addEmployee(name, email, phone, role, active);
        System.out.println("Employee added successfully.");
    }

    private void editEmployee() {
        System.out.print("Enter employee ID to edit: ");
        int id = readInt();

        Employee employee = employeeService.getEmployeeById(id);
        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("Leave a field blank to keep its current value.");

        System.out.print("Name (" + employee.getName() + "): ");
        String name = scanner.nextLine();

        System.out.print("Email (" + employee.getEmail() + "): ");
        String email = scanner.nextLine();

        System.out.print("Phone (" + employee.getPhone() + "): ");
        String phone = scanner.nextLine();

        System.out.print("Role (" + employee.getRole() + "): ");
        String role = scanner.nextLine();

        System.out.print("Active? (current: " + (employee.isActive() ? "yes" : "no") + ") [y/n/blank to keep]: ");
        String activeInput = scanner.nextLine().trim().toLowerCase();

        String updatedName = name.isBlank() ? employee.getName() : name;
        String updatedEmail = email.isBlank() ? employee.getEmail() : email;
        String updatedPhone = phone.isBlank() ? employee.getPhone() : phone;
        String updatedRole = role.isBlank() ? employee.getRole() : role;
        boolean updatedActive = employee.isActive();

        if ("y".equals(activeInput) || "yes".equals(activeInput)) {
            updatedActive = true;
        } else if ("n".equals(activeInput) || "no".equals(activeInput)) {
            updatedActive = false;
        }

        boolean updated = employeeService.updateEmployee(id, updatedName, updatedEmail, updatedPhone, updatedRole, updatedActive);
        System.out.println(updated ? "Employee updated successfully." : "Employee update failed.");
    }

    private void removeEmployee() {
        System.out.print("Enter employee ID to remove: ");
        int id = readInt();
        boolean removed = employeeService.deleteEmployee(id);
        System.out.println(removed ? "Employee removed successfully." : "Employee not found.");
    }

    private void listEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    private boolean readActiveStatus() {
        while (true) {
            System.out.print("Active employee? [y/n]: ");
            String input = scanner.nextLine().trim().toLowerCase();

            if ("y".equals(input) || "yes".equals(input)) {
                return true;
            }

            if ("n".equals(input) || "no".equals(input)) {
                return false;
            }

            System.out.println("Please enter y or n.");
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
}

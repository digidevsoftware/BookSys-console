package booksys.restaurant;

import java.util.List;
import java.util.Scanner;

public class RestaurantTableConsoleUi {
    private final RestaurantTableService restaurantTableService;
    private final Scanner scanner;

    public RestaurantTableConsoleUi(RestaurantTableService restaurantTableService, Scanner scanner) {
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
                        addTable();
                        break;
                    case "2":
                        editTable();
                        break;
                    case "3":
                        removeTable();
                        break;
                    case "4":
                        listTables();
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
        System.out.println("=== Restaurant Tables ===");
        System.out.println("1. Add table");
        System.out.println("2. Edit table");
        System.out.println("3. Remove table");
        System.out.println("4. List tables");
        System.out.println("5. Back");
        System.out.print("Choose an option: ");
    }

    private void addTable() {
        System.out.print("Table name/number: ");
        String tableName = scanner.nextLine();

        System.out.print("Capacity: ");
        int capacity = readInt();

        boolean active = readActiveStatus();

        restaurantTableService.addTable(tableName, capacity, active);
        System.out.println("Table added successfully.");
    }

    private void editTable() {
        listTables();
        System.out.print("Enter table ID to edit: ");
        int id = readInt();

        RestaurantTable table = restaurantTableService.getTableById(id);
        if (table == null) {
            System.out.println("Table not found.");
            return;
        }

        System.out.print("Table name (" + table.getTableName() + "): ");
        String tableName = scanner.nextLine();

        System.out.print("Capacity (" + table.getCapacity() + "): ");
        String capacityInput = scanner.nextLine().trim();

        System.out.print("Active? (current: " + (table.isActive() ? "yes" : "no") + ") [y/n/blank to keep]: ");
        String activeInput = scanner.nextLine().trim().toLowerCase();

        String updatedName = tableName.isBlank() ? table.getTableName() : tableName;
        int updatedCapacity = capacityInput.isBlank() ? table.getCapacity() : parseInt(capacityInput, "capacity");
        boolean updatedActive = table.isActive();

        if ("y".equals(activeInput) || "yes".equals(activeInput)) {
            updatedActive = true;
        } else if ("n".equals(activeInput) || "no".equals(activeInput)) {
            updatedActive = false;
        }

        boolean updated = restaurantTableService.updateTable(id, updatedName, updatedCapacity, updatedActive);
        System.out.println(updated ? "Table updated successfully." : "Table update failed.");
    }

    private void removeTable() {
        listTables();
        System.out.print("Enter table ID to remove: ");
        int id = readInt();
        boolean removed = restaurantTableService.deleteTable(id);
        System.out.println(removed ? "Table removed successfully." : "Table not found.");
    }

    private void listTables() {
        List<RestaurantTable> tables = restaurantTableService.getAllTables();

        if (tables.isEmpty()) {
            System.out.println("No tables found.");
            return;
        }

        for (RestaurantTable table : tables) {
            System.out.println(table);
        }
    }

    private boolean readActiveStatus() {
        while (true) {
            System.out.print("Active table? [y/n]: ");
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

    private int parseInt(String value, String fieldName) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid " + fieldName + ".");
        }
    }
}

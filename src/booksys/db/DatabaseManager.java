package booksys.db;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private final SQLiteConnector connector;

    public DatabaseManager(SQLiteConnector connector) {
        this.connector = connector;
    }

    public void initialize() {
        String createEmployeesTable = "CREATE TABLE IF NOT EXISTS employees (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "email TEXT NOT NULL UNIQUE, " +
                "phone TEXT, " +
                "role TEXT NOT NULL, " +
                "active INTEGER NOT NULL DEFAULT 1 CHECK (active IN (0, 1))" +
                ")";

        String createShiftsTable = "CREATE TABLE IF NOT EXISTS shifts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "employee_id INTEGER NOT NULL, " +
                "shift_date TEXT NOT NULL, " +
                "start_time TEXT NOT NULL, " +
                "end_time TEXT NOT NULL, " +
                "break_minutes INTEGER NOT NULL DEFAULT 0 CHECK (break_minutes >= 0), " +
                "FOREIGN KEY (employee_id) REFERENCES employees(id)" +
                ")";

        String createAbsencesTable = "CREATE TABLE IF NOT EXISTS absences (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "employee_id INTEGER NOT NULL, " +
                "absence_date TEXT NOT NULL, " +
                "absence_type TEXT NOT NULL, " +
                "note TEXT, " +
                "FOREIGN KEY (employee_id) REFERENCES employees(id)" +
                ")";

        String createRestaurantTablesTable = "CREATE TABLE IF NOT EXISTS restaurant_tables (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "table_name TEXT NOT NULL, " +
                "capacity INTEGER NOT NULL CHECK (capacity > 0), " +
                "active INTEGER NOT NULL DEFAULT 1 CHECK (active IN (0, 1))" +
                ")";

        String createBookingsTable = "CREATE TABLE IF NOT EXISTS bookings (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "customer_name TEXT NOT NULL, " +
                "customer_phone TEXT NOT NULL, " +
                "customer_email TEXT, " +
                "booking_date TEXT NOT NULL, " +
                "booking_time TEXT NOT NULL, " +
                "party_size INTEGER NOT NULL CHECK (party_size > 0), " +
                "table_id INTEGER NOT NULL, " +
                "notes TEXT, " +
                "FOREIGN KEY (table_id) REFERENCES restaurant_tables(id)" +
                ")";

        try (Connection connection = connector.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(createEmployeesTable);
            statement.execute(createShiftsTable);
            statement.execute(createAbsencesTable);
            statement.execute(createRestaurantTablesTable);
            statement.execute(createBookingsTable);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialise database: " + e.getMessage(), e);
        }
    }
}

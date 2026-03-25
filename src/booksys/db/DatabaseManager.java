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

        try (Connection connection = connector.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(createEmployeesTable);
            statement.execute(createShiftsTable);
            statement.execute(createAbsencesTable);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialise database: " + e.getMessage(), e);
        }
    }
}

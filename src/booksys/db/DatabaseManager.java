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

        try (Connection connection = connector.getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute(createEmployeesTable);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialise database: " + e.getMessage(), e);
        }
    }
}

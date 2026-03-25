package booksys.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLiteConnector {
    private static final String DB_URL = "jdbc:sqlite:booksys.db";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
}

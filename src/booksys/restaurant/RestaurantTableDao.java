package booksys.restaurant;

import booksys.db.SQLiteConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RestaurantTableDao {
    private final SQLiteConnector connector;

    public RestaurantTableDao(SQLiteConnector connector) {
        this.connector = connector;
    }

    public void addTable(RestaurantTable restaurantTable) {
        String sql = "INSERT INTO restaurant_tables(table_name, capacity, active) VALUES (?, ?, ?)";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, restaurantTable.getTableName());
            statement.setInt(2, restaurantTable.getCapacity());
            statement.setInt(3, restaurantTable.isActive() ? 1 : 0);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add restaurant table: " + e.getMessage(), e);
        }
    }

    public List<RestaurantTable> getAllTables() {
        String sql = "SELECT id, table_name, capacity, active FROM restaurant_tables ORDER BY id";
        List<RestaurantTable> tables = new ArrayList<>();

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                tables.add(mapRow(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load restaurant tables: " + e.getMessage(), e);
        }

        return tables;
    }

    public RestaurantTable getTableById(int id) {
        String sql = "SELECT id, table_name, capacity, active FROM restaurant_tables WHERE id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load restaurant table: " + e.getMessage(), e);
        }

        return null;
    }

    public boolean updateTable(RestaurantTable restaurantTable) {
        String sql = "UPDATE restaurant_tables SET table_name = ?, capacity = ?, active = ? WHERE id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, restaurantTable.getTableName());
            statement.setInt(2, restaurantTable.getCapacity());
            statement.setInt(3, restaurantTable.isActive() ? 1 : 0);
            statement.setInt(4, restaurantTable.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update restaurant table: " + e.getMessage(), e);
        }
    }

    public boolean deleteTable(int id) {
        String sql = "DELETE FROM restaurant_tables WHERE id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete restaurant table: " + e.getMessage(), e);
        }
    }

    private RestaurantTable mapRow(ResultSet resultSet) throws SQLException {
        return new RestaurantTable(
                resultSet.getInt("id"),
                resultSet.getString("table_name"),
                resultSet.getInt("capacity"),
                resultSet.getInt("active") == 1
        );
    }
}

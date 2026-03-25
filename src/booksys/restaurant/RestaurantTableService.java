package booksys.restaurant;

import java.util.List;

public class RestaurantTableService {
    private final RestaurantTableDao restaurantTableDao;

    public RestaurantTableService(RestaurantTableDao restaurantTableDao) {
        this.restaurantTableDao = restaurantTableDao;
    }

    public void addTable(String tableName, int capacity, boolean active) {
        validateTable(tableName, capacity);
        restaurantTableDao.addTable(new RestaurantTable(tableName.trim(), capacity, active));
    }

    public List<RestaurantTable> getAllTables() {
        return restaurantTableDao.getAllTables();
    }

    public RestaurantTable getTableById(int id) {
        return restaurantTableDao.getTableById(id);
    }

    public boolean updateTable(int id, String tableName, int capacity, boolean active) {
        validateTable(tableName, capacity);

        RestaurantTable existingTable = restaurantTableDao.getTableById(id);
        if (existingTable == null) {
            return false;
        }

        existingTable.setTableName(tableName.trim());
        existingTable.setCapacity(capacity);
        existingTable.setActive(active);

        return restaurantTableDao.updateTable(existingTable);
    }

    public boolean deleteTable(int id) {
        return restaurantTableDao.deleteTable(id);
    }

    private void validateTable(String tableName, int capacity) {
        if (tableName == null || tableName.trim().isEmpty()) {
            throw new IllegalArgumentException("Table name is required.");
        }

        if (capacity <= 0) {
            throw new IllegalArgumentException("Table capacity must be greater than zero.");
        }
    }
}

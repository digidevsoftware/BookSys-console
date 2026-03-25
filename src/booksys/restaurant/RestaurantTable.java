package booksys.restaurant;

public class RestaurantTable {
    private int id;
    private String tableName;
    private int capacity;
    private boolean active;

    public RestaurantTable() {
    }

    public RestaurantTable(int id, String tableName, int capacity, boolean active) {
        this.id = id;
        this.tableName = tableName;
        this.capacity = capacity;
        this.active = active;
    }

    public RestaurantTable(String tableName, int capacity, boolean active) {
        this.tableName = tableName;
        this.capacity = capacity;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "RestaurantTable{" +
                "id=" + id +
                ", tableName='" + tableName + '\'' +
                ", capacity=" + capacity +
                ", active=" + active +
                '}';
    }
}

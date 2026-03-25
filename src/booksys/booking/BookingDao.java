package booksys.booking;

import booksys.db.SQLiteConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookingDao {
    private final SQLiteConnector connector;

    public BookingDao(SQLiteConnector connector) {
        this.connector = connector;
    }

    public void addBooking(Booking booking) {
        String sql = "INSERT INTO bookings(customer_name, customer_phone, customer_email, booking_date, booking_time, party_size, table_id, notes) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, booking.getCustomerName());
            statement.setString(2, booking.getCustomerPhone());
            statement.setString(3, booking.getCustomerEmail());
            statement.setString(4, booking.getBookingDate());
            statement.setString(5, booking.getBookingTime());
            statement.setInt(6, booking.getPartySize());
            statement.setInt(7, booking.getTableId());
            statement.setString(8, booking.getNotes());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add booking: " + e.getMessage(), e);
        }
    }

    public List<Booking> getAllBookings() {
        String sql = "SELECT b.id, b.customer_name, b.customer_phone, b.customer_email, b.booking_date, b.booking_time, b.party_size, b.table_id, t.table_name, b.notes " +
                "FROM bookings b JOIN restaurant_tables t ON b.table_id = t.id " +
                "ORDER BY b.booking_date, b.booking_time, b.id";
        List<Booking> bookings = new ArrayList<>();

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                bookings.add(mapRow(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load bookings: " + e.getMessage(), e);
        }

        return bookings;
    }

    public Booking getBookingById(int id) {
        String sql = "SELECT b.id, b.customer_name, b.customer_phone, b.customer_email, b.booking_date, b.booking_time, b.party_size, b.table_id, t.table_name, b.notes " +
                "FROM bookings b JOIN restaurant_tables t ON b.table_id = t.id WHERE b.id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load booking: " + e.getMessage(), e);
        }

        return null;
    }

    public boolean updateBooking(Booking booking) {
        String sql = "UPDATE bookings SET customer_name = ?, customer_phone = ?, customer_email = ?, booking_date = ?, booking_time = ?, party_size = ?, table_id = ?, notes = ? WHERE id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, booking.getCustomerName());
            statement.setString(2, booking.getCustomerPhone());
            statement.setString(3, booking.getCustomerEmail());
            statement.setString(4, booking.getBookingDate());
            statement.setString(5, booking.getBookingTime());
            statement.setInt(6, booking.getPartySize());
            statement.setInt(7, booking.getTableId());
            statement.setString(8, booking.getNotes());
            statement.setInt(9, booking.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update booking: " + e.getMessage(), e);
        }
    }

    public boolean deleteBooking(int id) {
        String sql = "DELETE FROM bookings WHERE id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete booking: " + e.getMessage(), e);
        }
    }

    public boolean hasConflictingBooking(int tableId, String bookingDate, String bookingTime, Integer excludedBookingId) {
        String sql = "SELECT COUNT(*) FROM bookings WHERE table_id = ? AND booking_date = ? AND booking_time = ?" +
                (excludedBookingId != null ? " AND id <> ?" : "");

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, tableId);
            statement.setString(2, bookingDate);
            statement.setString(3, bookingTime);
            if (excludedBookingId != null) {
                statement.setInt(4, excludedBookingId);
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() && resultSet.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to check booking conflict: " + e.getMessage(), e);
        }
    }

    private Booking mapRow(ResultSet resultSet) throws SQLException {
        return new Booking(
                resultSet.getInt("id"),
                resultSet.getString("customer_name"),
                resultSet.getString("customer_phone"),
                resultSet.getString("customer_email"),
                resultSet.getString("booking_date"),
                resultSet.getString("booking_time"),
                resultSet.getInt("party_size"),
                resultSet.getInt("table_id"),
                resultSet.getString("table_name"),
                resultSet.getString("notes")
        );
    }
}

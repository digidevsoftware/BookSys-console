package booksys.shift;

import booksys.db.SQLiteConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ShiftDao {
    private final SQLiteConnector connector;

    public ShiftDao(SQLiteConnector connector) {
        this.connector = connector;
    }

    public void addShift(Shift shift) {
        String sql = "INSERT INTO shifts(employee_id, shift_date, start_time, end_time, break_minutes) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, shift.getEmployeeId());
            statement.setString(2, shift.getShiftDate());
            statement.setString(3, shift.getStartTime());
            statement.setString(4, shift.getEndTime());
            statement.setInt(5, shift.getBreakMinutes());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add shift: " + e.getMessage(), e);
        }
    }

    public List<Shift> getAllShifts() {
        String sql = "SELECT s.id, s.employee_id, e.name AS employee_name, s.shift_date, s.start_time, s.end_time, s.break_minutes " +
                "FROM shifts s JOIN employees e ON s.employee_id = e.id " +
                "ORDER BY s.shift_date, s.start_time, s.id";
        List<Shift> shifts = new ArrayList<>();

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                shifts.add(mapRow(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load shifts: " + e.getMessage(), e);
        }

        return shifts;
    }

    public Shift getShiftById(int id) {
        String sql = "SELECT s.id, s.employee_id, e.name AS employee_name, s.shift_date, s.start_time, s.end_time, s.break_minutes " +
                "FROM shifts s JOIN employees e ON s.employee_id = e.id WHERE s.id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load shift: " + e.getMessage(), e);
        }

        return null;
    }

    public boolean updateShift(Shift shift) {
        String sql = "UPDATE shifts SET employee_id = ?, shift_date = ?, start_time = ?, end_time = ?, break_minutes = ? WHERE id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, shift.getEmployeeId());
            statement.setString(2, shift.getShiftDate());
            statement.setString(3, shift.getStartTime());
            statement.setString(4, shift.getEndTime());
            statement.setInt(5, shift.getBreakMinutes());
            statement.setInt(6, shift.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update shift: " + e.getMessage(), e);
        }
    }

    public boolean deleteShift(int id) {
        String sql = "DELETE FROM shifts WHERE id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete shift: " + e.getMessage(), e);
        }
    }

    public boolean hasOverlappingShift(int employeeId, String shiftDate, String startTime, String endTime, Integer excludedShiftId) {
        String sql = "SELECT COUNT(*) FROM shifts WHERE employee_id = ? AND shift_date = ? " +
                "AND start_time < ? AND end_time > ?" +
                (excludedShiftId != null ? " AND id <> ?" : "");

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employeeId);
            statement.setString(2, shiftDate);
            statement.setString(3, endTime);
            statement.setString(4, startTime);
            if (excludedShiftId != null) {
                statement.setInt(5, excludedShiftId);
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() && resultSet.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to check overlapping shifts: " + e.getMessage(), e);
        }
    }

    private Shift mapRow(ResultSet resultSet) throws SQLException {
        return new Shift(
                resultSet.getInt("id"),
                resultSet.getInt("employee_id"),
                resultSet.getString("employee_name"),
                resultSet.getString("shift_date"),
                resultSet.getString("start_time"),
                resultSet.getString("end_time"),
                resultSet.getInt("break_minutes")
        );
    }
}

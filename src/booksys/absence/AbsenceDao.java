package booksys.absence;

import booksys.db.SQLiteConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AbsenceDao {
    private final SQLiteConnector connector;

    public AbsenceDao(SQLiteConnector connector) {
        this.connector = connector;
    }

    public void addAbsence(Absence absence) {
        String sql = "INSERT INTO absences(employee_id, absence_date, absence_type, note) VALUES (?, ?, ?, ?)";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, absence.getEmployeeId());
            statement.setString(2, absence.getAbsenceDate());
            statement.setString(3, absence.getAbsenceType());
            statement.setString(4, absence.getNote());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to add absence: " + e.getMessage(), e);
        }
    }

    public List<Absence> getAllAbsences() {
        String sql = "SELECT a.id, a.employee_id, e.name AS employee_name, a.absence_date, a.absence_type, a.note " +
                "FROM absences a JOIN employees e ON a.employee_id = e.id " +
                "ORDER BY a.absence_date, a.id";
        List<Absence> absences = new ArrayList<>();

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                absences.add(mapRow(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load absences: " + e.getMessage(), e);
        }

        return absences;
    }

    public Absence getAbsenceById(int id) {
        String sql = "SELECT a.id, a.employee_id, e.name AS employee_name, a.absence_date, a.absence_type, a.note " +
                "FROM absences a JOIN employees e ON a.employee_id = e.id WHERE a.id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapRow(resultSet);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load absence: " + e.getMessage(), e);
        }

        return null;
    }

    public boolean updateAbsence(Absence absence) {
        String sql = "UPDATE absences SET employee_id = ?, absence_date = ?, absence_type = ?, note = ? WHERE id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, absence.getEmployeeId());
            statement.setString(2, absence.getAbsenceDate());
            statement.setString(3, absence.getAbsenceType());
            statement.setString(4, absence.getNote());
            statement.setInt(5, absence.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update absence: " + e.getMessage(), e);
        }
    }

    public boolean deleteAbsence(int id) {
        String sql = "DELETE FROM absences WHERE id = ?";

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete absence: " + e.getMessage(), e);
        }
    }

    public boolean hasAbsenceOnDate(int employeeId, String absenceDate, Integer excludedAbsenceId) {
        String sql = "SELECT COUNT(*) FROM absences WHERE employee_id = ? AND absence_date = ?" +
                (excludedAbsenceId != null ? " AND id <> ?" : "");

        try (Connection connection = connector.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employeeId);
            statement.setString(2, absenceDate);
            if (excludedAbsenceId != null) {
                statement.setInt(3, excludedAbsenceId);
            }

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next() && resultSet.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to check absence date: " + e.getMessage(), e);
        }
    }

    public boolean isEmployeeAbsentOnDate(int employeeId, String absenceDate) {
        return hasAbsenceOnDate(employeeId, absenceDate, null);
    }

    private Absence mapRow(ResultSet resultSet) throws SQLException {
        return new Absence(
                resultSet.getInt("id"),
                resultSet.getInt("employee_id"),
                resultSet.getString("employee_name"),
                resultSet.getString("absence_date"),
                resultSet.getString("absence_type"),
                resultSet.getString("note")
        );
    }
}

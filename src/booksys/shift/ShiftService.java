package booksys.shift;

import booksys.absence.AbsenceService;
import booksys.employee.Employee;
import booksys.employee.EmployeeService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ShiftService {
    private final ShiftDao shiftDao;
    private final EmployeeService employeeService;
    private final AbsenceService absenceService;

    public ShiftService(ShiftDao shiftDao, EmployeeService employeeService, AbsenceService absenceService) {
        this.shiftDao = shiftDao;
        this.employeeService = employeeService;
        this.absenceService = absenceService;
    }

    public void addShift(int employeeId, String shiftDate, String startTime, String endTime, int breakMinutes) {
        validateShift(employeeId, shiftDate, startTime, endTime, breakMinutes, null);
        shiftDao.addShift(new Shift(employeeId, shiftDate.trim(), startTime.trim(), endTime.trim(), breakMinutes));
    }

    public List<Shift> getAllShifts() {
        return shiftDao.getAllShifts();
    }

    public Shift getShiftById(int id) {
        return shiftDao.getShiftById(id);
    }

    public boolean updateShift(int id, int employeeId, String shiftDate, String startTime, String endTime, int breakMinutes) {
        Shift existingShift = shiftDao.getShiftById(id);
        if (existingShift == null) {
            return false;
        }

        validateShift(employeeId, shiftDate, startTime, endTime, breakMinutes, id);

        existingShift.setEmployeeId(employeeId);
        existingShift.setShiftDate(shiftDate.trim());
        existingShift.setStartTime(startTime.trim());
        existingShift.setEndTime(endTime.trim());
        existingShift.setBreakMinutes(breakMinutes);

        return shiftDao.updateShift(existingShift);
    }

    public boolean deleteShift(int id) {
        return shiftDao.deleteShift(id);
    }

    private void validateShift(int employeeId, String shiftDate, String startTime, String endTime, int breakMinutes, Integer excludedShiftId) {
        Employee employee = employeeService.getEmployeeById(employeeId);
        if (employee == null) {
            throw new IllegalArgumentException("Employee does not exist.");
        }

        if (!employee.isActive()) {
            throw new IllegalArgumentException("Only active employees can be assigned to shifts.");
        }

        LocalDate parsedDate = parseDate(shiftDate);
        LocalTime parsedStart = parseTime(startTime, "Start time");
        LocalTime parsedEnd = parseTime(endTime, "End time");

        if (!parsedEnd.isAfter(parsedStart)) {
            throw new IllegalArgumentException("End time must be after start time.");
        }

        if (breakMinutes < 0) {
            throw new IllegalArgumentException("Break minutes cannot be negative.");
        }

        long totalShiftMinutes = java.time.Duration.between(parsedStart, parsedEnd).toMinutes();
        if (breakMinutes >= totalShiftMinutes) {
            throw new IllegalArgumentException("Break minutes must be shorter than the shift length.");
        }

        String normalizedDate = parsedDate.toString();
        String normalizedStart = parsedStart.toString();
        String normalizedEnd = parsedEnd.toString();

        if (absenceService.isEmployeeAbsentOnDate(employeeId, normalizedDate)) {
            throw new IllegalArgumentException("This employee is marked absent on that date.");
        }

        if (shiftDao.hasOverlappingShift(employeeId, normalizedDate, normalizedStart, normalizedEnd, excludedShiftId)) {
            throw new IllegalArgumentException("This employee already has an overlapping shift.");
        }
    }

    private LocalDate parseDate(String value) {
        try {
            return LocalDate.parse(value.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Date must be in YYYY-MM-DD format.");
        }
    }

    private LocalTime parseTime(String value, String fieldName) {
        try {
            return LocalTime.parse(value.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(fieldName + " must be in HH:MM format.");
        }
    }
}

package booksys.absence;

import booksys.employee.Employee;
import booksys.employee.EmployeeService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AbsenceService {
    private final AbsenceDao absenceDao;
    private final EmployeeService employeeService;

    public AbsenceService(AbsenceDao absenceDao, EmployeeService employeeService) {
        this.absenceDao = absenceDao;
        this.employeeService = employeeService;
    }

    public void addAbsence(int employeeId, String absenceDate, String absenceType, String note) {
        validateAbsence(employeeId, absenceDate, absenceType, null);
        absenceDao.addAbsence(new Absence(employeeId, normalizeDate(absenceDate), normalizeType(absenceType), normalizeNote(note)));
    }

    public List<Absence> getAllAbsences() {
        return absenceDao.getAllAbsences();
    }

    public Absence getAbsenceById(int id) {
        return absenceDao.getAbsenceById(id);
    }

    public boolean updateAbsence(int id, int employeeId, String absenceDate, String absenceType, String note) {
        Absence existingAbsence = absenceDao.getAbsenceById(id);
        if (existingAbsence == null) {
            return false;
        }

        validateAbsence(employeeId, absenceDate, absenceType, id);

        existingAbsence.setEmployeeId(employeeId);
        existingAbsence.setAbsenceDate(normalizeDate(absenceDate));
        existingAbsence.setAbsenceType(normalizeType(absenceType));
        existingAbsence.setNote(normalizeNote(note));

        return absenceDao.updateAbsence(existingAbsence);
    }

    public boolean deleteAbsence(int id) {
        return absenceDao.deleteAbsence(id);
    }

    public boolean isEmployeeAbsentOnDate(int employeeId, String absenceDate) {
        return absenceDao.isEmployeeAbsentOnDate(employeeId, normalizeDate(absenceDate));
    }

    private void validateAbsence(int employeeId, String absenceDate, String absenceType, Integer excludedAbsenceId) {
        Employee employee = employeeService.getEmployeeById(employeeId);
        if (employee == null) {
            throw new IllegalArgumentException("Employee does not exist.");
        }

        if (!employee.isActive()) {
            throw new IllegalArgumentException("Only active employees can be marked absent.");
        }

        String normalizedDate = normalizeDate(absenceDate);
        String normalizedType = normalizeType(absenceType);

        if (!"holiday".equals(normalizedType) && !"sickness".equals(normalizedType)) {
            throw new IllegalArgumentException("Absence type must be holiday or sickness.");
        }

        if (absenceDao.hasAbsenceOnDate(employeeId, normalizedDate, excludedAbsenceId)) {
            throw new IllegalArgumentException("This employee is already marked absent on that date.");
        }
    }

    private String normalizeDate(String value) {
        try {
            return LocalDate.parse(value.trim()).toString();
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Date must be in YYYY-MM-DD format.");
        }
    }

    private String normalizeType(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Absence type is required.");
        }
        return value.trim().toLowerCase();
    }

    private String normalizeNote(String value) {
        return value == null ? "" : value.trim();
    }
}

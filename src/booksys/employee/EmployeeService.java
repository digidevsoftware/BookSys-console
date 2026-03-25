package booksys.employee;

import java.util.List;

public class EmployeeService {
    private final EmployeeDao employeeDao;

    public EmployeeService(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    public void addEmployee(String name, String email, String phone, String role, boolean active) {
        validateEmployeeFields(name, email, phone, role);
        employeeDao.addEmployee(new Employee(name.trim(), email.trim(), phone.trim(), role.trim(), active));
    }

    public List<Employee> getAllEmployees() {
        return employeeDao.getAllEmployees();
    }

    public Employee getEmployeeById(int id) {
        return employeeDao.getEmployeeById(id);
    }

    public boolean updateEmployee(int id, String name, String email, String phone, String role, boolean active) {
        validateEmployeeFields(name, email, phone, role);

        Employee existingEmployee = employeeDao.getEmployeeById(id);
        if (existingEmployee == null) {
            return false;
        }

        existingEmployee.setName(name.trim());
        existingEmployee.setEmail(email.trim());
        existingEmployee.setPhone(phone.trim());
        existingEmployee.setRole(role.trim());
        existingEmployee.setActive(active);

        return employeeDao.updateEmployee(existingEmployee);
    }

    public boolean deleteEmployee(int id) {
        return employeeDao.deleteEmployee(id);
    }

    private void validateEmployeeFields(String name, String email, String phone, String role) {
        if (isBlank(name)) {
            throw new IllegalArgumentException("Name is required.");
        }

        if (isBlank(email) || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("A valid email is required.");
        }

        if (isBlank(role)) {
            throw new IllegalArgumentException("Role is required.");
        }

        if (!isBlank(phone) && phone.trim().length() < 7) {
            throw new IllegalArgumentException("Phone number must be at least 7 characters if provided.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}

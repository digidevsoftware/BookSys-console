package booksys.reports;

public class EmployeeShiftTotalReportItem {
    private final String employeeName;
    private final int shiftCount;
    private final int totalBreakMinutes;

    public EmployeeShiftTotalReportItem(String employeeName, int shiftCount, int totalBreakMinutes) {
        this.employeeName = employeeName;
        this.shiftCount = shiftCount;
        this.totalBreakMinutes = totalBreakMinutes;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getShiftCount() {
        return shiftCount;
    }

    public int getTotalBreakMinutes() {
        return totalBreakMinutes;
    }
}

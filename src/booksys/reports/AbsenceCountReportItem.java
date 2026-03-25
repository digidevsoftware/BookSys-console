package booksys.reports;

public class AbsenceCountReportItem {
    private final String employeeName;
    private final int absenceCount;

    public AbsenceCountReportItem(String employeeName, int absenceCount) {
        this.employeeName = employeeName;
        this.absenceCount = absenceCount;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getAbsenceCount() {
        return absenceCount;
    }
}

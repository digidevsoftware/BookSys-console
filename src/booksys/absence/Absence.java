package booksys.absence;

public class Absence {
    private int id;
    private int employeeId;
    private String employeeName;
    private String absenceDate;
    private String absenceType;
    private String note;

    public Absence() {
    }

    public Absence(int id, int employeeId, String employeeName, String absenceDate, String absenceType, String note) {
        this.id = id;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.absenceDate = absenceDate;
        this.absenceType = absenceType;
        this.note = note;
    }

    public Absence(int employeeId, String absenceDate, String absenceType, String note) {
        this.employeeId = employeeId;
        this.absenceDate = absenceDate;
        this.absenceType = absenceType;
        this.note = note;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getAbsenceDate() {
        return absenceDate;
    }

    public void setAbsenceDate(String absenceDate) {
        this.absenceDate = absenceDate;
    }

    public String getAbsenceType() {
        return absenceType;
    }

    public void setAbsenceType(String absenceType) {
        this.absenceType = absenceType;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public String toString() {
        return "Absence{" +
                "id=" + id +
                ", employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", absenceDate='" + absenceDate + '\'' +
                ", absenceType='" + absenceType + '\'' +
                ", note='" + note + '\'' +
                '}';
    }
}

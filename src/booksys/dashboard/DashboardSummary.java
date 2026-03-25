package booksys.dashboard;

public class DashboardSummary {
    private final int totalEmployees;
    private final int totalBookings;
    private final int totalShifts;
    private final int totalAbsences;
    private final int totalTables;
    private final int todaysBookings;
    private final int todaysShifts;
    private final int upcomingAbsences;

    public DashboardSummary(int totalEmployees, int totalBookings, int totalShifts, int totalAbsences, int totalTables, int todaysBookings, int todaysShifts, int upcomingAbsences) {
        this.totalEmployees = totalEmployees;
        this.totalBookings = totalBookings;
        this.totalShifts = totalShifts;
        this.totalAbsences = totalAbsences;
        this.totalTables = totalTables;
        this.todaysBookings = todaysBookings;
        this.todaysShifts = todaysShifts;
        this.upcomingAbsences = upcomingAbsences;
    }

    public int getTotalEmployees() {
        return totalEmployees;
    }

    public int getTotalBookings() {
        return totalBookings;
    }

    public int getTotalShifts() {
        return totalShifts;
    }

    public int getTotalAbsences() {
        return totalAbsences;
    }

    public int getTotalTables() {
        return totalTables;
    }

    public int getTodaysBookings() {
        return todaysBookings;
    }

    public int getTodaysShifts() {
        return todaysShifts;
    }

    public int getUpcomingAbsences() {
        return upcomingAbsences;
    }
}

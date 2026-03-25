package booksys.reports;

public class BusiestDayReportItem {
    private final String bookingDate;
    private final int bookingCount;

    public BusiestDayReportItem(String bookingDate, int bookingCount) {
        this.bookingDate = bookingDate;
        this.bookingCount = bookingCount;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public int getBookingCount() {
        return bookingCount;
    }
}

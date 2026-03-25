package booksys.reports;

import booksys.absence.Absence;
import booksys.absence.AbsenceDao;
import booksys.booking.Booking;
import booksys.booking.BookingDao;
import booksys.shift.Shift;
import booksys.shift.ShiftDao;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportsService {
    private final BookingDao bookingDao;
    private final ShiftDao shiftDao;
    private final AbsenceDao absenceDao;

    public ReportsService(BookingDao bookingDao, ShiftDao shiftDao, AbsenceDao absenceDao) {
        this.bookingDao = bookingDao;
        this.shiftDao = shiftDao;
        this.absenceDao = absenceDao;
    }

    public List<Booking> getBookingsByDate(String bookingDate) {
        String normalizedDate = normalizeDate(bookingDate);
        return bookingDao.getAllBookings().stream()
                .filter(booking -> normalizedDate.equals(booking.getBookingDate()))
                .collect(Collectors.toList());
    }

    public List<BusiestDayReportItem> getBusiestDays() {
        Map<String, Long> grouped = bookingDao.getAllBookings().stream()
                .collect(Collectors.groupingBy(Booking::getBookingDate, Collectors.counting()));

        return grouped.entrySet().stream()
                .map(entry -> new BusiestDayReportItem(entry.getKey(), entry.getValue().intValue()))
                .sorted(Comparator.comparingInt(BusiestDayReportItem::getBookingCount).reversed()
                        .thenComparing(BusiestDayReportItem::getBookingDate))
                .collect(Collectors.toList());
    }

    public List<EmployeeShiftTotalReportItem> getEmployeeShiftTotals() {
        Map<String, List<Shift>> grouped = shiftDao.getAllShifts().stream()
                .collect(Collectors.groupingBy(Shift::getEmployeeName));

        return grouped.entrySet().stream()
                .map(entry -> new EmployeeShiftTotalReportItem(
                        entry.getKey(),
                        entry.getValue().size(),
                        entry.getValue().stream().mapToInt(Shift::getBreakMinutes).sum()
                ))
                .sorted(Comparator.comparingInt(EmployeeShiftTotalReportItem::getShiftCount).reversed()
                        .thenComparing(EmployeeShiftTotalReportItem::getEmployeeName))
                .collect(Collectors.toList());
    }

    public List<AbsenceCountReportItem> getAbsenceCounts() {
        Map<String, Long> grouped = absenceDao.getAllAbsences().stream()
                .collect(Collectors.groupingBy(Absence::getEmployeeName, Collectors.counting()));

        return grouped.entrySet().stream()
                .map(entry -> new AbsenceCountReportItem(entry.getKey(), entry.getValue().intValue()))
                .sorted(Comparator.comparingInt(AbsenceCountReportItem::getAbsenceCount).reversed()
                        .thenComparing(AbsenceCountReportItem::getEmployeeName))
                .collect(Collectors.toList());
    }

    private String normalizeDate(String value) {
        try {
            return LocalDate.parse(value.trim()).toString();
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Date must be in YYYY-MM-DD format.");
        }
    }
}

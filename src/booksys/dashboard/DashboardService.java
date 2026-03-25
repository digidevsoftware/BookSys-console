package booksys.dashboard;

import booksys.absence.Absence;
import booksys.absence.AbsenceDao;
import booksys.booking.Booking;
import booksys.booking.BookingDao;
import booksys.employee.EmployeeDao;
import booksys.restaurant.RestaurantTableDao;
import booksys.shift.Shift;
import booksys.shift.ShiftDao;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class DashboardService {
    private final BookingDao bookingDao;
    private final ShiftDao shiftDao;
    private final AbsenceDao absenceDao;
    private final EmployeeDao employeeDao;
    private final RestaurantTableDao restaurantTableDao;

    public DashboardService(BookingDao bookingDao, ShiftDao shiftDao, AbsenceDao absenceDao, EmployeeDao employeeDao, RestaurantTableDao restaurantTableDao) {
        this.bookingDao = bookingDao;
        this.shiftDao = shiftDao;
        this.absenceDao = absenceDao;
        this.employeeDao = employeeDao;
        this.restaurantTableDao = restaurantTableDao;
    }

    public List<Booking> getTodaysBookings() {
        String today = LocalDate.now().toString();
        return bookingDao.getAllBookings().stream()
                .filter(booking -> today.equals(booking.getBookingDate()))
                .collect(Collectors.toList());
    }

    public List<Shift> getTodaysShifts() {
        String today = LocalDate.now().toString();
        return shiftDao.getAllShifts().stream()
                .filter(shift -> today.equals(shift.getShiftDate()))
                .collect(Collectors.toList());
    }

    public List<Absence> getUpcomingAbsences() {
        LocalDate today = LocalDate.now();
        return absenceDao.getAllAbsences().stream()
                .filter(absence -> !LocalDate.parse(absence.getAbsenceDate()).isBefore(today))
                .limit(10)
                .collect(Collectors.toList());
    }

    public DashboardSummary getSummary() {
        return new DashboardSummary(
                employeeDao.getAllEmployees().size(),
                bookingDao.getAllBookings().size(),
                shiftDao.getAllShifts().size(),
                absenceDao.getAllAbsences().size(),
                restaurantTableDao.getAllTables().size(),
                getTodaysBookings().size(),
                getTodaysShifts().size(),
                getUpcomingAbsences().size()
        );
    }
}

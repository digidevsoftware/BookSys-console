package booksys.booking;

import booksys.restaurant.RestaurantTable;
import booksys.restaurant.RestaurantTableService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

public class BookingService {
    private final BookingDao bookingDao;
    private final RestaurantTableService restaurantTableService;

    public BookingService(BookingDao bookingDao, RestaurantTableService restaurantTableService) {
        this.bookingDao = bookingDao;
        this.restaurantTableService = restaurantTableService;
    }

    public void addBooking(String customerName, String customerPhone, String customerEmail, String bookingDate, String bookingTime, int partySize, int tableId, String notes) {
        validateBooking(customerName, customerPhone, customerEmail, bookingDate, bookingTime, partySize, tableId, null);
        bookingDao.addBooking(new Booking(
                customerName.trim(),
                normalizePhone(customerPhone),
                normalizeEmail(customerEmail),
                normalizeDate(bookingDate),
                normalizeTime(bookingTime),
                partySize,
                tableId,
                normalizeNotes(notes)
        ));
    }

    public List<Booking> getAllBookings() {
        return bookingDao.getAllBookings();
    }

    public Booking getBookingById(int id) {
        return bookingDao.getBookingById(id);
    }

    public boolean updateBooking(int id, String customerName, String customerPhone, String customerEmail, String bookingDate, String bookingTime, int partySize, int tableId, String notes) {
        Booking existingBooking = bookingDao.getBookingById(id);
        if (existingBooking == null) {
            return false;
        }

        validateBooking(customerName, customerPhone, customerEmail, bookingDate, bookingTime, partySize, tableId, id);

        existingBooking.setCustomerName(customerName.trim());
        existingBooking.setCustomerPhone(normalizePhone(customerPhone));
        existingBooking.setCustomerEmail(normalizeEmail(customerEmail));
        existingBooking.setBookingDate(normalizeDate(bookingDate));
        existingBooking.setBookingTime(normalizeTime(bookingTime));
        existingBooking.setPartySize(partySize);
        existingBooking.setTableId(tableId);
        existingBooking.setNotes(normalizeNotes(notes));

        return bookingDao.updateBooking(existingBooking);
    }

    public boolean deleteBooking(int id) {
        return bookingDao.deleteBooking(id);
    }

    private void validateBooking(String customerName, String customerPhone, String customerEmail, String bookingDate, String bookingTime, int partySize, int tableId, Integer excludedBookingId) {
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name is required.");
        }

        String normalizedPhone = normalizePhone(customerPhone);
        if (normalizedPhone.isEmpty()) {
            throw new IllegalArgumentException("Customer phone is required.");
        }

        String normalizedEmail = normalizeEmail(customerEmail);
        if (!normalizedEmail.isEmpty() && (!normalizedEmail.contains("@") || !normalizedEmail.contains("."))) {
            throw new IllegalArgumentException("Customer email must be valid if provided.");
        }

        if (partySize <= 0) {
            throw new IllegalArgumentException("Party size must be greater than zero.");
        }

        String normalizedDate = normalizeDate(bookingDate);
        String normalizedTime = normalizeTime(bookingTime);

        RestaurantTable table = restaurantTableService.getTableById(tableId);
        if (table == null) {
            throw new IllegalArgumentException("Selected table does not exist.");
        }

        if (!table.isActive()) {
            throw new IllegalArgumentException("Selected table is not active.");
        }

        if (partySize > table.getCapacity()) {
            throw new IllegalArgumentException("Party size exceeds table capacity.");
        }

        if (bookingDao.hasConflictingBooking(tableId, normalizedDate, normalizedTime, excludedBookingId)) {
            throw new IllegalArgumentException("That table is already booked for the selected date and time.");
        }
    }

    private String normalizePhone(String value) {
        return value == null ? "" : value.trim();
    }

    private String normalizeEmail(String value) {
        return value == null ? "" : value.trim();
    }

    private String normalizeDate(String value) {
        try {
            return LocalDate.parse(value.trim()).toString();
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Booking date must be in YYYY-MM-DD format.");
        }
    }

    private String normalizeTime(String value) {
        try {
            return LocalTime.parse(value.trim()).toString();
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Booking time must be in HH:MM format.");
        }
    }

    private String normalizeNotes(String value) {
        return value == null ? "" : value.trim();
    }
}

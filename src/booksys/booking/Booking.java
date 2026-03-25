package booksys.booking;

public class Booking {
    private int id;
    private String customerName;
    private String customerPhone;
    private String customerEmail;
    private String bookingDate;
    private String bookingTime;
    private int partySize;
    private int tableId;
    private String tableName;
    private String notes;

    public Booking() {
    }

    public Booking(int id, String customerName, String customerPhone, String customerEmail, String bookingDate, String bookingTime, int partySize, int tableId, String tableName, String notes) {
        this.id = id;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.customerEmail = customerEmail;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.partySize = partySize;
        this.tableId = tableId;
        this.tableName = tableName;
        this.notes = notes;
    }

    public Booking(String customerName, String customerPhone, String customerEmail, String bookingDate, String bookingTime, int partySize, int tableId, String notes) {
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.customerEmail = customerEmail;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.partySize = partySize;
        this.tableId = tableId;
        this.notes = notes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(String bookingTime) {
        this.bookingTime = bookingTime;
    }

    public int getPartySize() {
        return partySize;
    }

    public void setPartySize(int partySize) {
        this.partySize = partySize;
    }

    public int getTableId() {
        return tableId;
    }

    public void setTableId(int tableId) {
        this.tableId = tableId;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", customerPhone='" + customerPhone + '\'' +
                ", customerEmail='" + customerEmail + '\'' +
                ", bookingDate='" + bookingDate + '\'' +
                ", bookingTime='" + bookingTime + '\'' +
                ", partySize=" + partySize +
                ", tableId=" + tableId +
                ", tableName='" + tableName + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}

# BookSys

BookSys is a starter employee shift and booking management system built with plain Java and SQL.

This first version focuses only on **employee management** so the project can grow step by step.

## Current Features

### Employee management
- Add employees
- Edit employees
- Remove employees
- List employees
- Store:
  - name
  - email
  - phone
  - role
  - active/inactive status

### Shift scheduling
- Create shifts by date
- Set start and end time
- Store break duration in minutes
- Assign employees to shifts
- Prevent overlapping shifts for the same employee
- Restrict shift assignment to active employees
- Prevent assigning staff to new shifts when they are marked absent on that date
- List, edit, and remove shifts

### Absence management
- Mark an employee as absent
- Record holiday or sickness
- Store an optional note
- List, edit, and remove absences
- Prevent duplicate absence records for the same employee on the same date

- SQLite database setup with SQL schema
- Console-based menu for simple local use

## Project Structure

```text
BookSys/
├── README.md
├── sql/
│   ├── sample-data.sql
│   └── schema.sql
└── src/
    └── booksys/
        ├── BookSysApp.java
        ├── db/
        │   ├── DatabaseManager.java
        │   └── SQLiteConnector.java
        ├── absence/
        │   ├── Absence.java
        │   ├── AbsenceConsoleUi.java
        │   ├── AbsenceDao.java
        │   └── AbsenceService.java
        ├── employee/
        │   ├── Employee.java
        │   ├── EmployeeDao.java
        │   ├── EmployeeService.java
        │   └── EmployeeConsoleUi.java
        └── shift/
            ├── Shift.java
            ├── ShiftConsoleUi.java
            ├── ShiftDao.java
            └── ShiftService.java
```

## Tech Choice

This starter version uses:
- **Java** for application logic
- **SQLite** for a simple local SQL database
- **JDBC** for database access

This keeps things lightweight and easy to expand later.

## How It Works

On startup, the app:
1. Connects to a local SQLite database file
2. Creates the employee table if it does not already exist
3. Opens a console menu for employee management

## Database

The SQL schema is stored in:
- `sql/schema.sql`

The application is designed to use a local database file named:
- `booksys.db`

## Notes About Running

This VM now has Java and the SQLite JDBC driver installed.

Installed packages:
- `openjdk-21-jdk`
- `libxerial-sqlite-jdbc-java`
- `libslf4j-java`

Included helper scripts:
- `./build.sh`
- `./run.sh`

Build the project:

```bash
./build.sh
```

Run the project:

```bash
./run.sh
```

Manual compile/run example:

```bash
javac -cp /usr/share/java/sqlite-jdbc.jar:/usr/share/java/slf4j-api.jar:/usr/share/java/slf4j-simple.jar -d out $(find src -name "*.java" | sort)
java -cp out:/usr/share/java/sqlite-jdbc.jar:/usr/share/java/slf4j-api.jar:/usr/share/java/slf4j-simple.jar booksys.BookSysApp
```

## Next Steps

Planned future modules:
- customer bookings
- simple reports

Recommended next build steps:
1. Add customers and bookings
2. Add reporting queries
3. Add search, filters, and better validation
4. Improve scheduling views by employee/date
5. Add multi-day holiday ranges later if needed

## Employee Fields

Each employee stores:
- `id`
- `name`
- `email`
- `phone`
- `role`
- `active`

## Shift Fields

Each shift stores:
- `id`
- `employee_id`
- `shift_date`
- `start_time`
- `end_time`
- `break_minutes`

## Scheduling Rules

- A shift can only be assigned to an existing employee
- A shift can only be assigned to an active employee
- A shift cannot be assigned if the employee is marked absent on that date
- End time must be after start time
- Break minutes cannot be negative
- Break minutes must be shorter than the shift length
- Overlapping shifts for the same employee on the same date are blocked

## Absence Rules

- An absence can only be recorded for an existing employee
- An absence can only be recorded for an active employee
- Absence date must be in `YYYY-MM-DD` format
- Absence type must be `holiday` or `sickness`
- Duplicate absences for the same employee on the same date are blocked

## Design Goal

Keep the first version simple, readable, and beginner-friendly while leaving room for proper expansion later.

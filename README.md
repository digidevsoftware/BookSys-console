# BookSys

BookSys is a starter employee shift and booking management system built with plain Java and SQL.

This first version focuses only on **employee management** so the project can grow step by step.

## Current Features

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
- SQLite database setup with SQL schema
- Console-based menu for simple local use

## Project Structure

```text
BookSys/
├── README.md
├── sql/
│   └── schema.sql
└── src/
    └── booksys/
        ├── BookSysApp.java
        ├── db/
        │   ├── DatabaseManager.java
        │   └── SQLiteConnector.java
        └── employee/
            ├── Employee.java
            ├── EmployeeDao.java
            ├── EmployeeService.java
            └── EmployeeConsoleUi.java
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

This VM currently does not have Java installed, so the project could not be compiled locally during setup.

Once Java is installed, the expected basic flow would be:

1. Install a JDK
2. Make sure the SQLite JDBC driver is available
3. Compile the source files
4. Run `booksys.BookSysApp`

Example compile/run approach after Java is installed:

```bash
javac -d out src/booksys/BookSysApp.java src/booksys/db/*.java src/booksys/employee/*.java
java -cp out booksys.BookSysApp
```

If you use the SQLite JDBC driver jar, include it on the classpath as well.

## Next Steps

Planned future modules:
- employee scheduling
- shift assignment
- holiday/absence tracking
- customer bookings
- simple reports

Recommended next build steps:
1. Add shift tables and assignment logic
2. Add absence/holiday records
3. Add customers and bookings
4. Add reporting queries
5. Add search, filters, and better validation

## Employee Fields

Each employee stores:
- `id`
- `name`
- `email`
- `phone`
- `role`
- `active`

## Design Goal

Keep the first version simple, readable, and beginner-friendly while leaving room for proper expansion later.

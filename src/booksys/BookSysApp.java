package booksys;

import booksys.db.DatabaseManager;
import booksys.db.SQLiteConnector;
import booksys.employee.EmployeeConsoleUi;
import booksys.employee.EmployeeDao;
import booksys.employee.EmployeeService;

import java.util.Scanner;

public class BookSysApp {
    public static void main(String[] args) {
        SQLiteConnector connector = new SQLiteConnector();
        DatabaseManager databaseManager = new DatabaseManager(connector);
        databaseManager.initialize();

        EmployeeDao employeeDao = new EmployeeDao(connector);
        EmployeeService employeeService = new EmployeeService(employeeDao);

        Scanner scanner = new Scanner(System.in);
        EmployeeConsoleUi consoleUi = new EmployeeConsoleUi(employeeService, scanner);
        consoleUi.start();
    }
}

# Employee Management System — Java Only

A beginner-friendly console project built with core Java. It does **not** use SQL,
MySQL, JDBC, Maven, or any external library.

## Features
- Add an employee
- View all employees
- Search by employee ID
- Update employee details
- Delete an employee
- Input validation

## Requirements
- JDK installed (the `java` and `javac` commands should work)
- VS Code or any text editor (optional)

## Run in VS Code terminal / PowerShell

1. Extract this ZIP.
2. Open the extracted `Employee-Management-Java-Only` folder in VS Code.
3. Open Terminal → New Terminal.
4. Compile:

   ```powershell
   javac -d out src\*.java
   ```

5. Run:

   ```powershell
   java -cp out EmployeeManagementSystem
   ```

## Important
This version stores employee records in an `ArrayList` in memory. Data is lost
when the program closes. It is designed as a simple core-Java learning project.

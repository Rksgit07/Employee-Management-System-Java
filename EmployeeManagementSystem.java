import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagementSystem {
    private static final ArrayList<Employee> employees = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add employee");
            System.out.println("2. View all employees");
            System.out.println("3. Search employee by ID");
            System.out.println("4. Update employee");
            System.out.println("5. Delete employee");
            System.out.println("0. Exit");
            choice = readInt("Enter choice: ");

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewEmployees(); break;
                case 3: searchEmployee(); break;
                case 4: updateEmployee(); break;
                case 5: deleteEmployee(); break;
                case 0: System.out.println("Thank you. Goodbye!"); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
        sc.close();
    }

    private static void addEmployee() {
        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter department: ");
        String department = sc.nextLine().trim();
        double salary = readDouble("Enter salary: ");

        Employee employee = new Employee(nextId++, name, department, salary);
        employees.add(employee);
        System.out.println("Employee added. ID = " + employee.getId());
    }

    private static void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        printHeader();
        for (Employee employee : employees) employee.display();
    }

    private static void searchEmployee() {
        int id = readInt("Enter employee ID: ");
        Employee employee = findById(id);
        if (employee == null) System.out.println("Employee not found.");
        else {
            printHeader();
            employee.display();
        }
    }

    private static void updateEmployee() {
        int id = readInt("Enter employee ID to update: ");
        Employee employee = findById(id);
        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.print("Enter new name: ");
        employee.setName(sc.nextLine().trim());
        System.out.print("Enter new department: ");
        employee.setDepartment(sc.nextLine().trim());
        employee.setSalary(readDouble("Enter new salary: "));
        System.out.println("Employee updated successfully.");
    }

    private static void deleteEmployee() {
        int id = readInt("Enter employee ID to delete: ");
        Employee employee = findById(id);
        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }
        employees.remove(employee);
        System.out.println("Employee deleted successfully.");
    }

    private static Employee findById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) return employee;
        }
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value < 0) {
                    System.out.println("Salary cannot be negative.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void printHeader() {
        System.out.printf("%-6s %-20s %-18s %s%n",
                "ID", "NAME", "DEPARTMENT", "SALARY");
        System.out.println("--------------------------------------------------------------");
    }
}

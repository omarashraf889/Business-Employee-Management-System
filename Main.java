import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Employee> employees = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n--- EMPLOYEE MANAGEMENT MENU ---");
            System.out.println("1. Add New Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Total Payroll");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    viewTotalPayroll();
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting System. Total Employees Created: " + Employee.employeeCount);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addEmployee() {
        System.out.println("\nSelect Type: 1. Manager | 2. SalesPerson | 3. Intern");
        int type = scanner.nextInt();

        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        System.out.print("Enter Name: ");
        String name = scanner.next();
        System.out.print("Enter Base Salary: ");
        double salary = scanner.nextDouble();

        if (type == 1) {
            System.out.print("Enter Bonus: ");
            double bonus = scanner.nextDouble();
            employees.add(new Manager(id, name, salary, bonus));
        } else if (type == 2) {
            System.out.print("Enter Commission: ");
            double comm = scanner.nextDouble();
            employees.add(new SalesPerson(id, name, salary, comm));
        } else if (type == 3) {
            employees.add(new Intern(id, name, salary));
        } else {
            System.out.println("Invalid Employee Type.");
        }
    }
    private static void viewAllEmployees() {
        System.out.println("\n--- Employee List ---");
        for (Employee emp : employees) {
            emp.displayInfo();

            String role = "Unknown";
            if (emp instanceof Manager) role = "Manager";
            else if (emp instanceof SalesPerson) role = "SalesPerson";
            else if (emp instanceof Intern) role = "Intern";

            System.out.println("Detected Role: " + role);
            System.out.println("--------------------");
        }
    }

    private static void viewTotalPayroll() {
        double total = 0;
        for (Employee emp : employees) {
            total += emp.calculateSalary();
        }
        System.out.println("\nTotal Payroll Cost: $" + total);
        System.out.println("Total Employees: " + Employee.employeeCount);
    }
}
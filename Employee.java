public class Employee {
    private int id;
    private String name;
    private double baseSalary;
    public static int employeeCount = 0;
    public Employee(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        employeeCount++;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getBaseSalary() {
        return baseSalary;
    }
    public double calculateSalary() {
        return baseSalary;
    }

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Base Salary:" + baseSalary);
    }
}
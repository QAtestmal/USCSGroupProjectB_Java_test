public class Employee {

    protected String id;
    protected String name;
    protected int basicSalary;

    public Employee(String id, String name, int basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    // Method to be overridden
    public int calculateSalary() {
        return basicSalary;
    }

    public void printDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
    }
}

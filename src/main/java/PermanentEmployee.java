public class PermanentEmployee extends Employee {

    public PermanentEmployee(String id, String name, int basicSalary) {
        super(id, name, basicSalary);
    }

    @Override
    public int calculateSalary() {
        int allowance = basicSalary * 20 / 100;
        int tax = basicSalary * 10 / 100;
        return basicSalary + allowance - tax;
    }

    @Override
    public void printDetails() {
        System.out.println("Employee Type: Permanent");
        super.printDetails();
    }
}

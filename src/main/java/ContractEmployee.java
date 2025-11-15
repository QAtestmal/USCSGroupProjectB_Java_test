public class ContractEmployee extends Employee {

    public ContractEmployee(String id, String name, int basicSalary) {
        super(id, name, basicSalary);
    }

    @Override
    public int calculateSalary() {
        int tax = basicSalary * 5 / 100;
        return basicSalary - tax;
    }

    @Override
    public void printDetails() {
        System.out.println("Employee Type: Contract");
        super.printDetails();
    }
}

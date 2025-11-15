public class MainProgram {

    public static void main(String[] args) {

        PermanentEmployee p1 = new PermanentEmployee("001", "Kamal", 250000);
        ContractEmployee c1 = new ContractEmployee("002", "Dilhara", 250000);

        // Permanent Employee
        p1.printDetails();
        System.out.println("Salary: " + p1.calculateSalary());
        System.out.println("-------------------------------");

        // Contract Employee
        c1.printDetails();
        System.out.println("Salary: " + c1.calculateSalary());
    }
}
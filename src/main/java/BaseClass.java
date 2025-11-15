public class BaseClass {

     int basicSalary = 250000;
    public int calculateSalary(int basicSalary ) {
        return basicSalary ;

    }

    public static void main(String[] args) {
        BaseClass B1= new BaseClass();
        PermanentEmployee e1=new PermanentEmployee();
                ContractEmployee  e2=new ContractEmployee();
                B1.calculateSalary(e1.basicSalary);
                e1.PrintEmployeeDetails("Kamal", "001");
                System.out.println("Salary : " + e1.calculateSalary(B1.basicSalary));
                e2.PrintEmployeeDetails("Dilhara", "002");
                System.out.println("Salary : " + e2.calculateSalary(B1.basicSalary));

        }
}

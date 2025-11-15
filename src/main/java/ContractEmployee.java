public class ContractEmployee extends BaseClass{

    public void PrintEmployeeDetails(String name, String id){
        System.out.println("Employee Id: "+ id+" " + "Employee Type: Contract"  + " " +"Employee Name: "+ name );

    }

    public int calculateSalary(int basicSalary) {
        int salary = basicSalary - (basicSalary * 5 / 100);
        return salary;
    }
}



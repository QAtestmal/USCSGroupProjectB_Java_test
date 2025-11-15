public class PermanentEmployee extends BaseClass {

    public void PrintEmployeeDetails(String name, String id){
        System.out.println("Employee Id: "+ id+" " + "Employee Type: Permenent"  + " " +"Employee Name: "+ name );

    }
    public int calculateSalary(int basicSalary) {
       int salary = basicSalary + (basicSalary * 20 / 100) - (basicSalary * 10 / 100);
        return salary;
    }


}

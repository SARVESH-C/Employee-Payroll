public class Employee{
    String name;
    int employeeId;
    double baseSalary;
    static int counter = 0;

    public Employee(String name, double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
        this.employeeId = ++counter;
    }
}
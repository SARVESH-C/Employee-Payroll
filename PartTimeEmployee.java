public class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    public PartTimeEmployee(String name, double hourlyRate, int hoursWorked){
        super(name,0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    public void calculateSalary(){
        double totalSalary = hourlyRate*hoursWorked;
        System.out.println("Total Salary is " + totalSalary);
    }
    
}

public class FullTimeEmployee extends Employee {
    double monthlyBonus;

    public FullTimeEmployee(String name, double baseSalary, double monthlyBonus){
    super(name,baseSalary);
    this.monthlyBonus = monthlyBonus;
    }

    public void calculateSalary(){
        double totalSalary = baseSalary+ monthlyBonus;
        System.out.println("Total Salary is " + totalSalary);
    }

    
}

public class Main {
    public static void main(String[] args) {
        FullTimeEmployee fullTimeEmployee = new FullTimeEmployee("Rajib", 36000, 5000);
        fullTimeEmployee.calculateSalary();

        PartTimeEmployee partTimeEmployee = new PartTimeEmployee("Sajib", 150,120);
        partTimeEmployee.calculateSalary();
    }

}

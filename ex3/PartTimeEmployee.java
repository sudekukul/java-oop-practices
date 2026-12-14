package example.ex3;

public class PartTimeEmployee extends Employee {

    private int hoursworked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, double baseSalary, int hoursWorked, double hourlyRate) {
        super(name, id, baseSalary);
        this.hoursworked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (hoursworked * hourlyRate);
    }

    @Override
    public double calculateTax() {
        return calculateSalary() * 0.10;
    }

    @Override
    public String toString() {
        return " | Type: Part-Time | Hours: " + hoursworked + " | Net Salary: " + (calculateSalary() - calculateTax());
    }

}

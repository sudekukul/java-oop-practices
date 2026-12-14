package example.ex3;

public abstract class Employee implements Taxable {

    protected String name;
    protected int id;
    protected double baseSalary;

    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
        this.id = id;

    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Base Salary: " + baseSalary;
    }

    public boolean equals(Employee e) {
        return this.id == e.id;
    }

}

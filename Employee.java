abstract class Employee {
    protected String name;
    protected int id;
    protected double salary;

    public Employee(String name, int id, double salary) throws Exception {
        if (salary < 0) throw new Exception("Salary cannot be negative.");
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public abstract double calculateSalary();
}
class Manager extends Employee {
    private double bonus;

    public Manager(String name, int id, double salary, double bonus) throws Exception {
        super(name, id, salary);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return salary + bonus;
    }
}

class Developer extends Employee {
    private double overtimePay;

    public Developer(String name, int id, double salary, double overtimePay) throws Exception {
        super(name, id, salary);
        this.overtimePay = overtimePay;
    }

    @Override
    public double calculateSalary() {
        return salary + overtimePay;
    }
}

public class EmployeeTest{
    public static void main(String[] args) {
        try {
            Employee emp1 = new Manager("Ravi", 1, 40000, 5000);
            Employee emp2 = new Developer("Anita", 2, 35000, 3000);

            System.out.println("Manager Salary: " + emp1.calculateSalary());
            System.out.println("Developer Salary: " + emp2.calculateSalary());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


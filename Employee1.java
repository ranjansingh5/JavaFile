// Custom Exception
class InvalidSalaryException extends Exception {
    public InvalidSalaryException(String message) {
        super(message);
    }
}

// Base Class
class Employee1 {
    private String name;
    private double salary;

    public Employee1(String name, double salary) throws InvalidSalaryException {
        if (salary <= 0) {
            throw new InvalidSalaryException("Salary must be positive.");
        }
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }

    public double calculateBonus() {
        return 0;
    }
}

// Permanent Employee
class PermanentEmployee extends Employee1 {
    public PermanentEmployee(String name, double salary) throws InvalidSalaryException {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20; // 20% bonus
    }
}

// Contract Employee
class ContractEmployee extends Employee1 {
    public ContractEmployee(String name, double salary) throws InvalidSalaryException {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10; // 10% bonus
    }
}

// Test Class
public class EmployeeBonusSystem {
    public static void main(String[] args) {
        try {
            Employee[] employees = {
                    new PermanentEmployee("Alice", 50000),
                    new ContractEmployee("Bob", 30000)
            };

            for (Employee e : employees) {
                System.out.println(e.getName() + " Bonus: " + e.calculateBonus());
            }

        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


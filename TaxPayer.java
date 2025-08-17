// Custom Exception
class InvalidIncomeException extends Exception {
    public InvalidIncomeException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class TaxPayer {
    private String name;
    private double income;

    public TaxPayer(String name, double income) throws InvalidIncomeException {
        if (income < 0) throw new InvalidIncomeException("Income cannot be negative");
        this.name = name;
        this.income = income;
    }

    public String getName() { return name; }
    public double getIncome() { return income; }

    public abstract double calculateTax();
}

// Subclasses
class Individual extends TaxPayer {
    public Individual(String name, double income) throws InvalidIncomeException {
        super(name, income);
    }
    public double calculateTax() {
        return getIncome() * 0.1; // 10% tax
    }
}

class Business extends TaxPayer {
    public Business(String name, double income) throws InvalidIncomeException {
        super(name, income);
    }
    public double calculateTax() {
        return getIncome() * 0.2; // 20% tax
    }
}

class Freelancer extends TaxPayer {
    public Freelancer(String name, double income) throws InvalidIncomeException {
        super(name, income);
    }
    public double calculateTax() {
        return getIncome() * 0.15; // 15% tax
    }
}

// Test
public class TaxCalculationSystem {
    public static void main(String[] args) {
        try {
            TaxPayer[] taxpayers = {
                    new Individual("Ramesh", 500000),
                    new Business("ABC Pvt Ltd", 2000000),
                    new Freelancer("Sita", 800000)
            };

            for (TaxPayer t : taxpayers) {
                System.out.println(t.getName() + " Tax: " + t.calculateTax());
            }
        } catch (InvalidIncomeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

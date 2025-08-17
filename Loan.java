public class Loan // Custom Exception for invalid amounts
class InvalidLoanAmountException extends Exception {
    public InvalidLoanAmountException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Loan {
    private String loanType;
    private double amount;
    private double rate; // annual interest rate in %

    public Loan(String loanType, double amount, double rate) throws InvalidLoanAmountException {
        if (amount <= 0) throw new InvalidLoanAmountException("Loan amount must be positive!");
        this.loanType = loanType;
        this.amount = amount;
        this.rate = rate;
    }

    public String getLoanType() { return loanType; }
    public double getAmount() { return amount; }
    public double getRate() { return rate; }

    public abstract double calculateInterest(int years);
}

// Subclasses
class HomeLoan extends Loan {
    public HomeLoan(double amount, double rate) throws InvalidLoanAmountException {
        super("Home Loan", amount, rate);
    }
    public double calculateInterest(int years) {
        return (getAmount() * getRate() * years) / 100;
    }
}

class CarLoan extends Loan {
    public CarLoan(double amount, double rate) throws InvalidLoanAmountException {
        super("Car Loan", amount, rate);
    }
    public double calculateInterest(int years) {
        return (getAmount() * getRate() * years) / 100;
    }
}

class EducationLoan extends Loan {
    public EducationLoan(double amount, double rate) throws InvalidLoanAmountException {
        super("Education Loan", amount, rate);
    }
    public double calculateInterest(int years) {
        // special rate: half interest during study period
        return ((getAmount() * getRate() * years) / 100) * 0.5;
    }
}

// Test
public class LoanProcessingSystem {
    public static void main(String[] args) {
        try {
            Loan[] loans = {
                    new HomeLoan(500000, 6.5),
                    new CarLoan(300000, 8.0),
                    new EducationLoan(200000, 5.0)
            };

            for (Loan loan : loans) {
                System.out.println(loan.getLoanType() + " Interest for 5 years: " +
                        loan.calculateInterest(5));
            }
        } catch (InvalidLoanAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
{
        }

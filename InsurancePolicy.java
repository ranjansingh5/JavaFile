// Custom Exception
class InvalidInsuranceDataException extends Exception {
    public InvalidInsuranceDataException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class InsurancePolicy {
    private String policyName;
    private int age;
    private double coverageAmount;

    public InsurancePolicy(String policyName, int age, double coverageAmount) throws InvalidInsuranceDataException {
        if (age <= 0) throw new InvalidInsuranceDataException("Age must be positive");
        if (coverageAmount <= 0) throw new InvalidInsuranceDataException("Coverage must be positive");
        this.policyName = policyName;
        this.age = age;
        this.coverageAmount = coverageAmount;
    }

    public String getPolicyName() { return policyName; }
    public int getAge() { return age; }
    public double getCoverageAmount() { return coverageAmount; }

    public abstract double calculatePremium();
}

// Subclasses
class HealthInsurance extends InsurancePolicy {
    public HealthInsurance(int age, double coverageAmount) throws InvalidInsuranceDataException {
        super("Health Insurance", age, coverageAmount);
    }
    public double calculatePremium() {
        return getCoverageAmount() * 0.02 + (getAge() * 10);
    }
}

class LifeInsurance extends InsurancePolicy {
    public LifeInsurance(int age, double coverageAmount) throws InvalidInsuranceDataException {
        super("Life Insurance", age, coverageAmount);
    }
    public double calculatePremium() {
        return getCoverageAmount() * 0.03 + (getAge() * 5);
    }
}

class TravelInsurance extends InsurancePolicy {
    public TravelInsurance(int age, double coverageAmount) throws InvalidInsuranceDataException {
        super("Travel Insurance", age, coverageAmount);
    }
    public double calculatePremium() {
        return getCoverageAmount() * 0.01 + (getAge() * 8);
    }
}

// Test
public class InsurancePolicySystem {
    public static void main(String[] args) {
        try {
            InsurancePolicy[] policies = {
                    new HealthInsurance(30, 500000),
                    new LifeInsurance(40, 1000000),
                    new TravelInsurance(25, 200000)
            };

            for (InsurancePolicy p : policies) {
                System.out.println(p.getPolicyName() + " Premium: " + p.calculatePremium());
            }
        } catch (InvalidInsuranceDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

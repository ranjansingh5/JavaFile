class Calculator {
    private double result;

    public Calculator() {
        this.result = 0;
    }

    public double add(double a, double b) {
        result = a + b;
        return result;
    }

    public double subtract(double a, double b) {
        result = a - b;
        return result;
    }

    public double multiply(double a, double b) {
        result = a * b;
        return result;
    }

    public double divide(double a, double b) throws Exception {
        if (b == 0) throw new Exception("Cannot divide by zero.");
        result = a / b;
        return result;
    }

    public double getResult() {
        return result;
    }
}

public class CalculatorTest {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        try {
            System.out.println("Add: " + calc.add(10, 5));
            System.out.println("Subtract: " + calc.subtract(10, 5));
            System.out.println("Multiply: " + calc.multiply(10, 5));
            System.out.println("Divide: " + calc.divide(10, 0));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


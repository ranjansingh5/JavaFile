// Custom Exceptions
class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Payment {
    private double amount;

    public Payment(double amount) throws InvalidPaymentException {
        if (amount <= 0) {
            throw new InvalidPaymentException("Amount must be positive.");
        }
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public abstract void processPayment() throws InvalidPaymentException;
}

// Credit Card Payment
class CreditCard extends Payment {
    private String cardNumber;

    public CreditCard(double amount, String cardNumber) throws InvalidPaymentException {
        super(amount);
        if (cardNumber == null || cardNumber.length() != 16) {
            throw new InvalidPaymentException("Invalid credit card number.");
        }
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card payment of $" + getAmount() + " for card " + cardNumber);
    }
}

// UPI Payment
class UPI extends Payment {
    private String upiId;

    public UPI(double amount, String upiId) throws InvalidPaymentException {
        super(amount);
        if (upiId == null || !upiId.contains("@")) {
            throw new InvalidPaymentException("Invalid UPI ID.");
        }
        this.upiId = upiId;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment of $" + getAmount() + " for UPI ID " + upiId);
    }
}

// NetBanking Payment
class NetBanking extends Payment {
    private String bankName;

    public NetBanking(double amount, String bankName) throws InvalidPaymentException {
        super(amount);
        if (bankName == null || bankName.isEmpty()) {
            throw new InvalidPaymentException("Invalid Bank Name.");
        }
        this.bankName = bankName;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing NetBanking payment of $" + getAmount() + " via " + bankName);
    }
}

// Test Class
public class OnlinePaymentGateway {
    public static void main(String[] args) {
        try {
            Payment[] payments = {
                    new CreditCard(2000, "1234567812345678"),
                    new UPI(500, "user@upi"),
                    new NetBanking(1500, "SBI")
            };

            for (Payment p : payments) {
                p.processPayment(); // Polymorphic call
            }

        } catch (InvalidPaymentException e) {
            System.out.println("Payment Error: " + e.getMessage());
        }
    }
}


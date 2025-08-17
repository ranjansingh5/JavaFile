// Custom Exception
class InvalidTransportDataException extends Exception {
    public InvalidTransportDataException(String message) {
        super(message);
    }
}

// Base Class
class Transport {
    private String type;
    private double ratePerKm;

    public Transport(String type, double ratePerKm) throws InvalidTransportDataException {
        if (ratePerKm <= 0) throw new InvalidTransportDataException("Rate per km must be positive");
        this.type = type;
        this.ratePerKm = ratePerKm;
    }

    public String getType() { return type; }
    public double getRatePerKm() { return ratePerKm; }

    public double calculateFare(double distance) throws InvalidTransportDataException {
        if (distance <= 0) throw new InvalidTransportDataException("Distance must be positive");
        return ratePerKm * distance;
    }
}

// Subclasses
class Bus extends Transport {
    public Bus(double ratePerKm) throws InvalidTransportDataException {
        super("Bus", ratePerKm);
    }
}

class Train extends Transport {
    public Train(double ratePerKm) throws InvalidTransportDataException {
        super("Train", ratePerKm);
    }
}

class Taxi extends Transport {
    public Taxi(double ratePerKm) throws InvalidTransportDataException {
        super("Taxi", ratePerKm);
    }
}

// Test
public class TransportFareCalculator {
    public static void main(String[] args) {
        try {
            Transport[] transports = {
                    new Bus(5.0),
                    new Train(3.0),
                    new Taxi(10.0)
            };

            for (Transport t : transports) {
                System.out.println(t.getType() + " fare for 15 km: " + t.calculateFare(15));
            }
        } catch (InvalidTransportDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


// Custom Exception
class InvalidStateException extends Exception {
    public InvalidStateException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Appliance {
    private String brand;
    private boolean isOn;

    public Appliance(String brand) {
        this.brand = brand;
        this.isOn = false;
    }

    public String getBrand() {
        return brand;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        this.isOn = on;
    }

    public abstract void turnOn() throws InvalidStateException;
    public abstract void turnOff() throws InvalidStateException;
}

// Fan Class
class Fan extends Appliance {
    public Fan(String brand) {
        super(brand);
    }

    @Override
    public void turnOn() throws InvalidStateException {
        if (isOn()) throw new InvalidStateException("Fan is already ON.");
        setOn(true);
        System.out.println(getBrand() + " Fan turned ON.");
    }

    @Override
    public void turnOff() throws InvalidStateException {
        if (!isOn()) throw new InvalidStateException("Fan is already OFF.");
        setOn(false);
        System.out.println(getBrand() + " Fan turned OFF.");
    }
}

// Light Class
class Light extends Appliance {
    public Light(String brand) {
        super(brand);
    }

    @Override
    public void turnOn() throws InvalidStateException {
        if (isOn()) throw new InvalidStateException("Light is already ON.");
        setOn(true);
        System.out.println(getBrand() + " Light turned ON.");
    }

    @Override
    public void turnOff() throws InvalidStateException {
        if (!isOn()) throw new InvalidStateException("Light is already OFF.");
        setOn(false);
        System.out.println(getBrand() + " Light turned OFF.");
    }
}

// AC Class
class AC extends Appliance {
    public AC(String brand) {
        super(brand);
    }

    @Override
    public void turnOn() throws InvalidStateException {
        if (isOn()) throw new InvalidStateException("AC is already ON.");
        setOn(true);
        System.out.println(getBrand() + " AC turned ON.");
    }

    @Override
    public void turnOff() throws InvalidStateException {
        if (!isOn()) throw new InvalidStateException("AC is already OFF.");
        setOn(false);
        System.out.println(getBrand() + " AC turned OFF.");
    }
}

// Test Class
public class ApplianceControlSystem {
    public static void main(String[] args) {
        Appliance[] appliances = {
                new Fan("Bajaj"),
                new Light("Philips"),
                new AC("Samsung")
        };

        for (Appliance a : appliances) {
            try {
                a.turnOn();
                a.turnOff();
            } catch (InvalidStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}



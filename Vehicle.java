abstract class Vehicle {
    private String brand;
    private int speed;

    public Vehicle(String brand, int speed) throws Exception {
        if (speed < 0) throw new Exception("Speed cannot be negative.");
        this.brand = brand;
        this.speed = speed;
    }

    public abstract void display();
}

class Car extends Vehicle {
    public Car(String brand, int speed) throws Exception {
        super(brand, speed);
    }

    public void display() {
        System.out.println("Car is running.");
    }
}

class Bike extends Vehicle {
    public Bike(String brand, int speed) throws Exception {
        super(brand, speed);
    }

    public void display() {
        System.out.println("Bike is running.");
    }
}

public class VehicleTest {
    public static void main(String[] args) {
        try {
            Vehicle v1 = new Car("Toyota", 80);
            Vehicle v2 = new Bike("Yamaha", 60);

            v1.display();
            v2.display();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}



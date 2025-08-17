
abstract class Shape {
    public abstract double calculateArea();
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) throws Exception {
        if (radius < 0) throw new Exception("Radius cannot be negative.");
        this.radius = radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double length, width;

    public Rectangle(double length, double width) throws Exception {
        if (length < 0 || width < 0)
            throw new Exception("Length and width must be non-negative.");
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }
}

public class ShapeTest {
    public static void main(String[] args) {
        try {
            Shape c = new Circle(5);
            Shape r = new Rectangle(4, 6);

            System.out.println("Circle Area: " + c.calculateArea());
            System.out.println("Rectangle Area: " + r.calculateArea());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

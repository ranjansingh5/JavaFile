// Custom Exception
class InvalidDimensionException extends Exception {
    public InvalidDimensionException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Shape1 {
    public abstract void draw();
}

// Circle Class
class Circle extends Shape1 {
    private double radius;

    public Circle(double radius) throws InvalidDimensionException {
        if (radius <= 0) {
            throw new InvalidDimensionException("Radius must be positive.");
        }
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle with radius: " + radius);
    }
}

// Square Class
class Square extends Shape1 {
    private double side;

    public Square(double side) throws InvalidDimensionException {
        if (side <= 0) {
            throw new InvalidDimensionException("Side must be positive.");
        }
        this.side = side;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Square with side: " + side);
    }
}

// Triangle Class
class Triangle extends Shape1 {
    private double base, height;

    public Triangle(double base, double height) throws InvalidDimensionException {
        if (base <= 0 || height <= 0) {
            throw new InvalidDimensionException("Base and Height must be positive.");
        }
        this.base = base;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Triangle with base: " + base + " and height: " + height);
    }
}

// Test Class
public class ShapeDrawer {
    public static void main(String[] args) {
        try {
            Shape[] shapes = {
                    new Circle(5),
                    new Square(4),
                    new Triangle(3, 6)
            };

            for (Shape s : shapes) {
                s.draw(); // Polymorphic call
            }
        } catch (InvalidDimensionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

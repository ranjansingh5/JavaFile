
class InvalidAnimalDataException extends Exception {
    public InvalidAnimalDataException(String message) {
        super(message);
    }
}

abstract class Animal {
    private String name;

    public Animal(String name) throws InvalidAnimalDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidAnimalDataException("Animal name cannot be null or empty.");
        }
        this.name = name;
    }

    public String getName() { return name; }

    public abstract void makeSound();
}


class Dog extends Animal {
    public Dog(String name) throws InvalidAnimalDataException {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " says: Woof Woof!");
    }
}

class Cat extends Animal {
    public Cat(String name) throws InvalidAnimalDataException {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " says: Meow Meow!");
    }
}

class Cow extends Animal {
    public Cow(String name) throws InvalidAnimalDataException {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " says: Moo Moo!");
    }
}


public class AnimalSoundSimulator {

    public static void playSound(Animal a) {
        a.makeSound();
    }

    public static void main(String[] args) {
        try {
            Animal[] animals = {
                    new Dog("Tommy"),
                    new Cat("Kitty"),
                    new Cow("Gauri")
            };

            for (Animal a : animals) {
                playSound(a);
            }
        } catch (InvalidAnimalDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}



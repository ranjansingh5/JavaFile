// Custom Exception
class InvalidCharacterException extends Exception {
    public InvalidCharacterException(String message) {
        super(message);
    }
}

// Abstract Class
private String name;
private int health;
private String weapon;

public Character(String name, int health, String weapon) throws InvalidCharacterException {
    if (name == null || name.trim().isEmpty()) {
        throw new InvalidCharacterException("Character name cannot be empty!");
    }
    if (health <= 0) {
        throw new InvalidCharacterException("Health must be positive!");
    }
    if (weapon == null || weapon.trim().isEmpty()) {
        throw new InvalidCharacterException("Weapon cannot be empty!");
    }
    this.name = name;
    this.health = health;
    this.weapon = weapon;
}

public String getName() { return name; }
public int getHealth() { return health; }
public String getWeapon() { return weapon; }

public abstract void attack();
}

// Subclass: Warrior
class Warrior extends Character {
    public Warrior(String name, int health, String weapon) throws InvalidCharacterException {
        super(name, health, weapon);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " swings sword (" + getWeapon() + ") with strength!");
    }
}

// Subclass: Mage
class Mage extends Character {
    public Mage(String name, int health, String weapon) throws InvalidCharacterException {
        super(name, health, weapon);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " casts spell using " + getWeapon() + "!");
    }
}

// Subclass: Archer
class Archer extends Character {
    public Archer(String name, int health, String weapon) throws InvalidCharacterException {
        super(name, health, weapon);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " shoots arrow from " + getWeapon() + "!");
    }
}

// Test Class
public class GameCharacterSystem {
    public static void main(String[] args) {
        try {
            Character[] characters = {
                    new Warrior("Thor", 100, "Excalibur"),
                    new Mage("Merlin", 80, "Magic Staff"),
                    new Archer("Robin", 90, "Longbow")
            };

            for (Character c : characters) {
                c.attack(); // Polymorphism in action
            }

        } catch (InvalidCharacterException e) {
            System.out.println("Character Creation Error: " + e.getMessage());
        }
    }
}

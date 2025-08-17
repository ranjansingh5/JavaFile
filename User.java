// Custom Exception
class InvalidLoginException extends Exception {
    public InvalidLoginException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class User {
    private String username;
    private String password;

    public User(String username, String password) throws InvalidLoginException {
        if (username == null || password == null || username.isEmpty() || password.isEmpty()) {
            throw new InvalidLoginException("Username and password cannot be null/empty");
        }
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public abstract void login(String username, String password) throws InvalidLoginException;
}

// Subclasses
class Admin extends User {
    public Admin(String username, String password) throws InvalidLoginException {
        super(username, password);
    }
    public void login(String username, String password) throws InvalidLoginException {
        if (username.equals(getUsername()) && password.equals(getPassword())) {
            System.out.println("Admin logged in successfully!");
        } else {
            throw new InvalidLoginException("Invalid admin credentials");
        }
    }
}

class Editor extends User {
    public Editor(String username, String password) throws InvalidLoginException {
        super(username, password);
    }
    public void login(String username, String password) throws InvalidLoginException {
        if (username.equals(getUsername()) && password.equals(getPassword())) {
            System.out.println("Editor logged in successfully!");
        } else {
            throw new InvalidLoginException("Invalid editor credentials");
        }
    }
}

class Viewer extends User {
    public Viewer(String username, String password) throws InvalidLoginException {
        super(username, password);
    }
    public void login(String username, String password) throws InvalidLoginException {
        if (username.equals(getUsername()) && password.equals(getPassword())) {
            System.out.println("Viewer logged in successfully!");
        } else {
            throw new InvalidLoginException("Invalid viewer credentials");
        }
    }
}

// Test
public class UserLoginSystem {
    public static void main(String[] args) {
        try {
            User[] users = {
                    new Admin("admin1", "pass123"),
                    new Editor("editor1", "edit123"),
                    new Viewer("viewer1", "view123")
            };

            // Polymorphism
            for (User u : users) {
                try {
                    u.login(u.getUsername(), u.getPassword());
                } catch (InvalidLoginException e) {
                    System.out.println(e.getMessage());
                }
            }
        } catch (InvalidLoginException e) {
            System.out.println("Setup Error: " + e.getMessage());
        }
    }
}

// Custom Exception
class InvalidAccountException extends Exception {
    public InvalidAccountException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Account {
    private String username;
    private String password;

    public Account(String username, String password) throws InvalidAccountException {
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidAccountException("Username cannot be empty!");
        }
        if (password == null || password.trim().isEmpty()) {
            throw new InvalidAccountException("Password cannot be empty!");
        }
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }

    // Abstract Method
    public abstract void login() throws InvalidAccountException;
}

// Subclass: Google Account
class GoogleAccount extends Account {
    public GoogleAccount(String username, String password) throws InvalidAccountException {
        super(username, password);
    }

    @Override
    public void login() throws InvalidAccountException {
        if (!getUsername().contains("@gmail.com")) {
            throw new InvalidAccountException("Google login failed: Invalid Gmail ID.");
        }
        System.out.println("Google login successful for " + getUsername());
    }
}

// Subclass: Facebook Account
class FacebookAccount extends Account {
    public FacebookAccount(String username, String password) throws InvalidAccountException {
        super(username, password);
    }

    @Override
    public void login() throws InvalidAccountException {
        if (getPassword().length() < 6) {
            throw new InvalidAccountException("Facebook login failed: Weak password.");
        }
        System.out.println("Facebook login successful for " + getUsername());
    }
}

// Subclass: Twitter Account
class TwitterAccount extends Account {
    public TwitterAccount(String username, String password) throws InvalidAccountException {
        super(username, password);
    }

    @Override
    public void login() throws InvalidAccountException {
        if (!getUsername().startsWith("@")) {
            throw new InvalidAccountException("Twitter login failed: Username must start with @.");
        }
        System.out.println("Twitter login successful for " + getUsername());
    }
}

// Test Class
public class AccountLoginSystem {
    public static void main(String[] args) {
        try {
            Account[] accounts = {
                    new GoogleAccount("john@gmail.com", "12345"),
                    new FacebookAccount("johnFB", "mypassword"),
                    new TwitterAccount("@john", "secret")
            };

            for (Account acc : accounts) {
                acc.login(); // Polymorphism in action
            }

        } catch (InvalidAccountException e) {
            System.out.println("Login Error: " + e.getMessage());
        }
    }
}

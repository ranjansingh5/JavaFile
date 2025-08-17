// Custom Exception
class BorrowLimitExceededException extends Exception {
    public BorrowLimitExceededException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class LibraryMember {
    private String name;
    private int borrowedBooks;

    public LibraryMember(String name) {
        this.name = name;
        this.borrowedBooks = 0;
    }

    public String getName() { return name; }
    public int getBorrowedBooks() { return borrowedBooks; }

    public void incrementBorrowedBooks() { borrowedBooks++; }

    public abstract void borrowBook() throws BorrowLimitExceededException;
}

// Subclasses
class Student extends LibraryMember {
    private static final int BORROW_LIMIT = 5;

    public Student(String name) { super(name); }

    public void borrowBook() throws BorrowLimitExceededException {
        if (getBorrowedBooks() >= BORROW_LIMIT) {
            throw new BorrowLimitExceededException("Student limit reached (5 books).");
        }
        incrementBorrowedBooks();
        System.out.println(getName() + " borrowed a book (Student).");
    }
}

class Teacher extends LibraryMember {
    private static final int BORROW_LIMIT = 10;

    public Teacher(String name) { super(name); }

    public void borrowBook() throws BorrowLimitExceededException {
        if (getBorrowedBooks() >= BORROW_LIMIT) {
            throw new BorrowLimitExceededException("Teacher limit reached (10 books).");
        }
        incrementBorrowedBooks();
        System.out.println(getName() + " borrowed a book (Teacher).");
    }
}

class Guest extends LibraryMember {
    private static final int BORROW_LIMIT = 2;

    public Guest(String name) { super(name); }

    public void borrowBook() throws BorrowLimitExceededException {
        if (getBorrowedBooks() >= BORROW_LIMIT) {
            throw new BorrowLimitExceededException("Guest limit reached (2 books).");
        }
        incrementBorrowedBooks();
        System.out.println(getName() + " borrowed a book (Guest).");
    }
}

// Test
public class LibraryMemberSystem {
    public static void main(String[] args) {
        LibraryMember[] members = {
                new Student("Ravi"),
                new Teacher("Sita"),
                new Guest("Mohan")
        };

        for (LibraryMember m : members) {
            try {
                m.borrowBook();
                m.borrowBook();
            } catch (BorrowLimitExceededException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

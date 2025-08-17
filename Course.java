// Custom Exception
class InvalidCourseDataException extends Exception {
    public InvalidCourseDataException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Course {
    private String courseCode;
    private int credits;

    public Course(String courseCode, int credits) throws InvalidCourseDataException {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new InvalidCourseDataException("Course code cannot be empty.");
        }
        if (credits <= 0) {
            throw new InvalidCourseDataException("Credits must be positive.");
        }
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public String getCourseCode() { return courseCode; }
    public int getCredits() { return credits; }

    public abstract int calculateWorkload();
}

// Subclasses
class TheoryCourse extends Course {
    public TheoryCourse(String code, int credits) throws InvalidCourseDataException {
        super(code, credits);
    }

    @Override
    public int calculateWorkload() {
        return getCredits() * 3; // 3 hours per credit for theory
    }
}

class LabCourse extends Course {
    public LabCourse(String code, int credits) throws InvalidCourseDataException {
        super(code, credits);
    }

    @Override
    public int calculateWorkload() {
        return getCredits() * 4; // 4 hours per credit for labs
    }
}

// Test Class
public class UniversityCourseSystem {
    public static void main(String[] args) {
        try {
            Course[] courses = {
                    new TheoryCourse("CS101", 3),
                    new LabCourse("CS102", 2)
            };

            for (Course c : courses) {
                System.out.println("Course: " + c.getCourseCode() +
                        " | Workload: " + c.calculateWorkload() + " hours/week");
            }
        } catch (InvalidCourseDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}



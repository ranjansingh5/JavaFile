abstract class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) throws Exception {
        if (name == null || name.isEmpty()) throw new Exception("Name cannot be null.");
        if (age < 0) throw new Exception("Age cannot be negative.");
        this.name = name;
        this.age = age;
    }

    public abstract void displayInfo();
}

class Doctor extends Person {
    private String specialization;

    public Doctor(String name, int age, String specialization) throws Exception {
        super(name, age);
        if (specialization == null || specialization.isEmpty())
            throw new Exception("Specialization cannot be empty.");
        this.specialization = specialization;
    }

    public void displayInfo() {
        System.out.println("Doctor: " + name + ", Age: " + age + ", Specialization: " + specialization);
    }
}

class Patient extends Person {
    private String disease;

    public Patient(String name, int age, String disease) throws Exception {
        super(name, age);
        if (disease == null || disease.isEmpty())
            throw new Exception("Disease cannot be empty.");
        this.disease = disease;
    }

    public void displayInfo() {
        System.out.println("Patient: " + name + ", Age: " + age + ", Disease: " + disease);
    }
}

public class HospitalTest {
    public static void main(String[] args) {
        try {
            Person doc = new Doctor("Dr. Ramesh", 45, "Cardiology");
            Person pat = new Patient("Sita", 30, "Fever");

            doc.displayInfo();
            pat.displayInfo();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


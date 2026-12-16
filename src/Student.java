import java.util.Locale;

/**
 * Represents a student with personal information, academic major, GPA, and earned credits.
 * Demonstrates encapsulation through private fields and validated getters/setters.
 */
public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    /**
     * Constructs a new Student with the specified name, ID, and major.
     * Initializes GPA to 0.0 and credits to 0.
     *
     * @param name  the student's full name
     * @param id    the student's unique ID
     * @param major the student's academic program
     */
    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.err.println("Error: Student name cannot be null or empty.");
            return;
        }
        this.name = name.trim();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            System.err.println("Error: Student ID cannot be null or empty.");
            return;
        }
        this.id = id.trim();
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            System.err.println("Error: Major cannot be null or empty.");
            return;
        }
        this.major = major.trim();
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) {
            System.err.println("Error: GPA must be between 0.0 and 4.0. Received: " + gpa);
            return;
        }
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            System.err.println("Error: Credits cannot be negative. Received: " + credits);
            return;
        }
        this.credits = credits;
    }

    /**
     * Increases the student's total earned credits by the specified positive amount.
     *
     * @param c number of credits to add
     */
    public void addCredits(int c) {
        if (c <= 0) {
            System.err.println("Error: Credits to add must be positive. Received: " + c);
            return;
        }
        this.credits += c;
    }

    /**
     * Updates the student's GPA after validating it falls within [0.0, 4.0].
     *
     * @param newGPA the updated GPA value
     */
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    /**
     * Checks whether the student qualifies for honors standing (GPA >= 3.5).
     *
     * @return true if GPA is at least 3.5, false otherwise
     */
    public boolean isHonors() {
        return this.gpa >= 3.5;
    }

    @Override
    public String toString() {
        return String.format(
            Locale.US,
            "Student{name='%s', id='%s', major='%s', gpa=%.2f, credits=%d, honors=%s}",
            name, id, major, gpa, credits, isHonors() ? "Yes" : "No"
        );
    }
}

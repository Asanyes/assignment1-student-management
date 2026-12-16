import java.util.Locale;

/**
 * Represents an academic course composed of an array of Student objects.
 * Demonstrates object composition, array management, and aggregate calculations.
 */
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    /**
     * Constructs a new Course with the given name, instructor, and maximum student capacity.
     *
     * @param courseName the name of the course
     * @param instructor the instructor's name
     * @param size       maximum number of students that can be enrolled
     */
    public Course(String courseName, String instructor, int size) {
        setCourseName(courseName);
        setInstructor(instructor);
        if (size <= 0) {
            System.err.println("Error: Course capacity must be positive. Defaulting to 1.");
            this.students = new Student[1];
        } else {
            this.students = new Student[size];
        }
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            System.err.println("Error: Course name cannot be null or empty.");
            return;
        }
        this.courseName = courseName.trim();
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        if (instructor == null || instructor.trim().isEmpty()) {
            System.err.println("Error: Instructor name cannot be null or empty.");
            return;
        }
        this.instructor = instructor.trim();
    }

    /**
     * Returns a copy of the enrolled students array to preserve encapsulation.
     *
     * @return a defensive copy of the students array
     */
    public Student[] getStudents() {
        Student[] copy = new Student[students.length];
        for (int i = 0; i < students.length; i++) {
            copy[i] = students[i];
        }
        return copy;
    }

    /**
     * Inserts a Student into the course array at the specified index.
     * Validates that the student is non-null and the index is within bounds.
     *
     * @param s     the Student object to insert
     * @param index the target index in the students array
     */
    public void addStudent(Student s, int index) {
        if (s == null) {
            System.err.println("Error: Cannot add a null Student to the course.");
            return;
        }
        if (index < 0 || index >= students.length) {
            System.err.println(
                "Error: Index " + index + " is out of bounds for course capacity " + students.length + "."
            );
            return;
        }
        students[index] = s;
    }

    /**
     * Computes the average GPA of all non-null students currently enrolled in the course.
     *
     * @return the average GPA, or 0.0 if no students are enrolled
     */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (Student student : students) {
            if (student != null) {
                sum += student.getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    /**
     * Finds and returns the enrolled student with the highest number of earned credits.
     *
     * @return the Student with maximum credits, or null if no students are enrolled
     */
    public Student highestCreditStudent() {
        Student topCreditStudent = null;

        for (Student student : students) {
            if (student != null) {
                if (topCreditStudent == null || student.getCredits() > topCreditStudent.getCredits()) {
                    topCreditStudent = student;
                }
            }
        }

        return topCreditStudent;
    }

    @Override
    public String toString() {
        int enrolledCount = 0;
        StringBuilder roster = new StringBuilder();

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                enrolledCount++;
                roster.append("\n  [").append(i).append("] ").append(students[i]);
            }
        }

        return String.format(
            Locale.US,
            "Course: %s | Instructor: %s | Enrolled: %d/%d | Average GPA: %.2f%n%s",
            courseName,
            instructor,
            enrolledCount,
            students.length,
            courseAverageGPA(),
            enrolledCount > 0 ? "Enrolled Students:" + roster : "No students enrolled."
        );
    }
}

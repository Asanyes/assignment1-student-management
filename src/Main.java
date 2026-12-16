import java.util.Locale;

public class Main {

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        Student topStudent = null;
        for (Student student : arr) {
            if (student != null) {
                if (topStudent == null || student.getGpa() > topStudent.getGpa()) {
                    topStudent = student;
                }
            }
        }
        return topStudent;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }

        int honorsCount = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                honorsCount++;
            }
        }
        return honorsCount;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }

        int sum = 0;
        for (Student student : arr) {
            if (student != null) {
                sum += student.getCredits();
            }
        }
        return sum;
    }

    public static void main(String[] args) {

        Student s1 = new Student("Aigerim Nurlan", "S1001", "Computer Science");
        Student s2 = new Student("Daniyar Kassym", "S1002", "Software Engineering");
        Student s3 = new Student("Madina Serik", "S1003", "Data Science");
        Student s4 = new Student("Timur Alimov", "S1004", "Cybersecurity");
        Student s5 = new Student("Amina Bekova", "S1005", "Computer Science");

        s1.updateGPA(3.85);
        s1.addCredits(45);

        s2.updateGPA(3.40);
        s2.addCredits(38);

        s3.updateGPA(3.92);
        s3.addCredits(52);

        s4.updateGPA(2.95);
        s4.addCredits(30);

        s5.updateGPA(3.60);
        s5.addCredits(60);

        System.out.println("=== Individual Student Details ===");
        Student[] studentList = { s1, s2, s3, s4, s5 };
        for (Student student : studentList) {
            System.out.println(student);
        }

        System.out.println("\n=== Course Summary & Composition ===");
        Course course = new Course("CS102: Object-Oriented Programming", "Dr. Alan Turing", 5);
        for (int i = 0; i < studentList.length; i++) {
            course.addStudent(studentList[i], i);
        }
        System.out.println(course);

        System.out.printf(Locale.US, "%nCourse Average GPA: %.2f%n", course.courseAverageGPA());
        Student maxCreditStudent = course.highestCreditStudent();
        System.out.println("Highest-Credit Student in Course: " + maxCreditStudent);

        System.out.println("\n=== Student Array Processing (Part 2) ===");
        Student topStudent = getTopStudent(studentList);
        int honorsCount = countHonors(studentList);
        int creditsTotal = totalCredits(studentList);

        System.out.println("Highest GPA Student: " + topStudent);
        System.out.println("Number of Honors Students (GPA >= 3.5): " + honorsCount);
        System.out.println("Total Credits Earned: " + creditsTotal);

        System.out.println("\n=== Validation & Error Handling Checks ===");
        s1.updateGPA(4.5);
        s1.addCredits(-5);
        course.addStudent(s1, 10);
        course.addStudent(null, 0);
    }
}

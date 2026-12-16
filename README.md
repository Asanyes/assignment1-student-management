# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project implements a console-based **Student Management System** in Java to demonstrate core Object-Oriented Programming (OOP) principles alongside Java fundamentals. The application models students and academic courses, manages student academic records (GPA and earned credits), and performs aggregate calculations over arrays of objects.

The codebase consists of three classes inside `src/`:
- **`Student`**: Models an individual student with encapsulated personal and academic fields (`name`, `id`, `major`, `gpa`, `credits`) and validated state-management methods.
- **`Course`**: Models an academic course using **composition** by holding an array of `Student` objects (`Student[] students`) along with methods for enrollment, average GPA computation, and identifying the highest-credit student.
- **`Main`**: Serves as the driver program that instantiates at least five `Student` objects, updates their GPAs and credits, populates a `Course` instance, executes static array-processing utilities (`getTopStudent`, `countHonors`, `totalCredits`), and demonstrates defensive error handling.

Together, these components integrate Java data types, conditionals, loops, arrays of objects, access modifiers (`private`/`public`), getters and setters, constructors, static helper methods, and clean `toString()` formatting.

---

## B. Class Descriptions

### 1. `Student` (`src/Student.java`)
- **Private Fields**:
  - `name` (`String`): Full name of the student.
  - `id` (`String`): Unique student identifier.
  - `major` (`String`): Academic program or major.
  - `gpa` (`double`): Current Grade Point Average (validated within `0.0` to `4.0`).
  - `credits` (`int`): Total earned credits (validated to be non-negative).
- **Constructor**:
  - `Student(String name, String id, String major)`: Validates and sets `name`, `id`, and `major`, and initializes `gpa = 0.0` and `credits = 0`.
- **Required Methods**:
  - Getters and setters for all fields (`getName`/`setName`, `getId`/`setId`, `getMajor`/`setMajor`, `getGpa`/`setGpa`, `getCredits`/`setCredits`) with input validation to preserve valid object state.
  - `addCredits(int c)`: Increases `credits` when given a positive value.
  - `updateGPA(double newGPA)`: Updates `gpa` after checking that `0.0 <= newGPA <= 4.0`.
  - `isHonors()`: Returns `true` if `gpa >= 3.5`, otherwise `false`.
  - `toString()`: Returns a formatted summary string of the student's fields and honors status.

### 2. `Course` (`src/Course.java`)
- **Private Fields**:
  - `courseName` (`String`): Name of the course.
  - `instructor` (`String`): Instructor name.
  - `students` (`Student[]`): Fixed-capacity array of `Student` objects.
- **Composition Relationship**:
  - `Course` has a **"has-a"** composition relationship with `Student`: a `Course` object owns and manages an internal `Student[]` array, keeping it `private` and returning a defensive copy in `getStudents()` so external callers cannot directly mutate the internal array.
- **Constructor**:
  - `Course(String courseName, String instructor, int size)`: Sets course metadata and allocates `new Student[size]` (defaulting to capacity `1` with an error message if a non-positive size is provided).
- **Required Methods**:
  - `addStudent(Student s, int index)`: Inserts `s` at `students[index]` after checking that `s != null` and `0 <= index < students.length`.
  - `courseAverageGPA()`: Iterates over non-null elements in `students`, computes the average GPA, and safely returns `0.0` if no students are enrolled.
  - `highestCreditStudent()`: Finds and returns the enrolled `Student` with the maximum `credits` (or `null` if the course is empty).
  - `toString()`: Returns a readable course summary including course name, instructor, enrollment count, average GPA, and enrolled student list.

### 3. `Main` (`src/Main.java`)
- **Driver Flow**: Creates five `Student` objects, updates their GPAs and credits, prints each student via `toString()`, creates a `Course` and enrolls the students, outputs the course summary, average GPA, and highest-credit student, and runs validation checks for invalid inputs.
- **Static Array Processing Methods**:
  - `getTopStudent(Student[] arr)`: Returns the `Student` with the highest GPA.
  - `countHonors(Student[] arr)`: Counts how many students satisfy `isHonors()`.
  - `totalCredits(Student[] arr)`: Sums `getCredits()` across all non-null students.

---

## C. Instructions to Compile and Run

Navigate to the `src/` directory and run:

```bash
cd src
javac *.java
java Main
```

---

## D. Screenshots

### Program Execution Output
![Program Output](docs/screenshots/program_output.png)

---

## E. Reflection

Building this Student Management System reinforced how encapsulation and composition make Java programs easier to reason about and maintain. By keeping every field `private` inside `Student` and `Course` and routing updates through validated setters and methods like `updateGPA`, `addCredits`, and `addStudent`, invalid states—such as negative credits, out-of-range GPAs, null student entries, or out-of-bounds array indices—are caught in one central place rather than scattered across the driver code.

One practical challenge during development was handling partially filled object arrays and locale-dependent formatting. When iterating through `Student[]` arrays in `Course` and the static helper methods in `Main`, every loop needed explicit `null` checks to avoid `NullPointerException`s and division-by-zero when calculating averages. Additionally, testing the output revealed that `String.format` uses the operating system's default locale (producing commas instead of dots for decimals on some systems), which was resolved cleanly by specifying `Locale.US`. Overall, structuring the code around well-defined classes and defensive checks resulted in clean, predictable, and modular OOP code.

# Assignment 1: Student Management System

## Project Overview
A console program in Java that manages students and a course.
It uses variables, conditions, loops, arrays, classes and encapsulation.

- `Student`: stores data about one student
- `Course`: stores a course and its students
- `Main`: creates the objects and prints the results

## Class Descriptions

### Student
**Fields (private):** name, id, major, gpa, credits.

**Constructor:** takes name, id and major; sets gpa to 0.0 and credits to 0.

**Methods:**
- getters and setters for all fields
- `addCredits(int c)` adds positive credits
- `updateGPA(double newGPA)` sets GPA (0.0 to 4.0)
- `isHonors()` returns true if GPA is 3.5 or higher
- `toString()` returns student information

### Course
**Fields (private):** courseName, instructor, students (array of Student).

**Composition:** a Course contains an array of Student objects.

**Methods:**
- `addStudent` puts a student into the array and checks the index
- `courseAverageGPA` calculates the average GPA
- `highestCreditStudent` finds the student with the most credits
- `toString` returns a course summary

## How to Compile and Run
```
cd src
javac *.java
java Main
```

## Screenshots
![Program output](docs/screenshots/output.png)

## Reflection
In the first trimester I studied C++, so variables, conditions and loops
were familiar. Java felt harder because all code is inside classes and
objects are created with new. The hardest parts for me were curly braces,
constructors and pushing the project to GitHub. One extra brace closed my
class too early and caused many errors.

I learned that private fields protect data inside a class. Setters can
check values, so a wrong GPA such as 10 is not saved. Splitting the program
into Student, Course and Main made it easier to understand.
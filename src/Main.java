public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Ali", "001", "IT"),
                new Student("Dana", "002", "CS"),
                new Student("Arman", "003", "SE"),
                new Student("Aigerim", "004", "IT"),
                new Student("Timur", "005", "CS")
        };
        double[] gpas = {3.8, 3.0, 3.9, 3.5, 2.7};
        int[] credits = {15, 30, 45, 20, 10};

        Course course = new Course("OOP", "Smith", students.length);

        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
            course.addStudent(students[i], i);
            System.out.println(students[i]);
        }

        System.out.println(course);
        System.out.println("Most credits: " + course.highestCreditStudent());
        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (top == null || s.getGpa() > top.getGpa()) {
                top = s;
            }
        }
        return top;
    }

    static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            total += s.getCredits();
        }
        return total;
    }
}
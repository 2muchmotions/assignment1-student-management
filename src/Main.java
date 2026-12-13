public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Ali", "001", "IT");
        s1.updateGPA(3.8);
        s1.addCredits(15);

        Student s2 = new Student("Dana", "002", "CS");
        s2.updateGPA(3.0);
        s2.addCredits(30);

        Course course = new Course("OOP", "Smith", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);

        System.out.println(course);
        System.out.println("Most credits: " + course.highestCreditStudent());
    }
}
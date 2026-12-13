public class Main {
    public static void main(String[] args) {
        Student s = new Student("Ali", "001", "IT");
        s.updateGPA(3.8);
        s.addCredits(15);
        System.out.println(s);
    }
}
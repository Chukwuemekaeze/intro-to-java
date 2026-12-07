public class App {
    public static void main(String[] args) throws Exception {
        Person person = new Person("Harry", "Potter");
        person.printFullName();

        Student student = new Student("Hermione", "Granger", 4.0);
        System.out.println(student.firstName + " " + student.lastName + " - GPA: " + student.gpa);
    }
}

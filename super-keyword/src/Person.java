public class Person {
    String firstName;
    String lastName;

    Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    void printFullName() {
        System.out.println(this.firstName + " " + this.lastName);
    }
}

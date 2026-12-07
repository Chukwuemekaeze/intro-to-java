public class App {
    public static void main(String[] args) throws Exception {
        // methods in java

        String name = "Patrick";
        int age = 38;

        happyBirthday(name, age);
    }

    static void happyBirthday(String name, int age) {
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday dea %s!\n", name);
        System.out.printf("You are now %d years old!\n", age);
        System.out.println("Happy Birthday to you!");
    }
}

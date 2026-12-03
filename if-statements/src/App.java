import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        // if statements
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        scanner.close();

        //GROUP 1
        if (name.isEmpty()) {
            System.out.println("You didn't enter a name.");
        } 
        else if (name.length() < 3) {
            System.out.println("Your name is too short.");
        } 
        else if (name.length() > 20) {
            System.out.println("Your name is too long.");
        } 
        else {
            System.out.println("Hello, " + name + "!");
        }


        //GROUP 2
        if (age >= 18) {
            System.out.println("You are an adult.");
        } 
        else  if (age < 0){
            System.out.println("Do you even exist yet?");
        }

        else  if (age == 0){
            System.out.println("You are a baby.");
        }

        else {
            System.out.println("You are a minor.");
        }
        
    }
}

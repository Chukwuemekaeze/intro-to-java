import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a day of the week: ");
        String day = scanner.nextLine();

        switch(day) {

            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> 
                System.out.println("It's a Weekday 💔");
            
            case "Saturday", "Sunday" -> System.out.println("It's a Weekend! 🎉");

            default -> System.out.printf("%s is not a valid day of the week! ❌\n", day);

        }

        scanner.close();
    }
}

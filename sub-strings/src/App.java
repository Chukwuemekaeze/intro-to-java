import java.util.Scanner;


public class App {
    public static void main(String[] args) {
        // .substring() = A method that extracts a part of a string 
        // .substring(startIndex, endIndex)

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        String username = email.substring(0, email.indexOf("@"));
        System.out.println(username);

        String domain = email.substring(email.indexOf("@") + 1);
        System.out.println(domain);

        scanner.close();
    }
}

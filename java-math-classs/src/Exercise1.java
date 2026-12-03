import java.util.Scanner;

public class Exercise1 {
    public static void main(String[] args) {

        // HYPOTENUSE c = Math.sqrt(a^2 + b^2)
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter side a: ");
        double a = scanner.nextDouble();

        System.out.print("Enter side b: ");
        double b = scanner.nextDouble();

        double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));


        System.out.println("the hypotenuse of Triangle abc is: " + c + "cm");

        scanner.close();



    }
}

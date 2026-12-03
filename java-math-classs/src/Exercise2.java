import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {

        Scanner mathScanner = new Scanner(System.in);

        System.out.print("Enter your radius: ");
        double radius = mathScanner.nextDouble();

        double circumference = 2 * Math.PI * radius;
        double area = Math.PI * Math.pow(radius, 2);
        double volume = (4.0/ 3.0) * Math.PI * Math.pow(radius, 3);

        System.out.println("The circumference, area and volume are: " + circumference + ", " + area + ", and " + volume + " respectively.");



        mathScanner.close();
    }
}

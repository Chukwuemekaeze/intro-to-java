import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        //Compound interest calc
        Scanner calcScanner = new Scanner(System.in);

        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Enter the principal amount: ");
        principal = calcScanner.nextDouble();

        System.out.print("Enter the annual interest rate (in %): ");
        rate = calcScanner.nextDouble()/100;

        System.out.print("Enter the number of times compounded per year: ");
        timesCompounded = calcScanner.nextInt();

        System.out.print("Enter the number of years: ");
        years = calcScanner.nextInt();

        amount = principal * Math.pow(1 + (rate / timesCompounded), timesCompounded * years);

        System.out.printf("The amount after %d years is: %.2f\n", years, amount);

        calcScanner.close();
        
    }
}

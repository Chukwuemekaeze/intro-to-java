import java.util.Scanner;

public class App {
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    String item;
    double price;
    int quantity;
    char currency = '₦';
    double total = 0.0; 
    

    System.out.print("What item do you want to buy? ");
    item = scanner.nextLine();
    System.out.print("What is the price of that? ");
    price = scanner.nextDouble();
    System.out.print("How many plates will that be? ");
    quantity = scanner.nextInt();

    total = price * quantity;


    System.out.println("Emeka wants to buy " + quantity + " plates of " + item + ".\nHis bill is " + currency + total);

    scanner.close();
    }
}

/*
Output:
Emeka wants to buy 7 plates of Abacha.
His bill is ₦14000.0
*/

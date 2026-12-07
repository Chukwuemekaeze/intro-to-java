import java.util.Scanner;

public class App2 {
    public static void main(String[] args) throws Exception {
        Scanner foodScanner = new Scanner(System.in);

        String[] fruits = new String[3];

        for(int i = 0; i < fruits.length; i++) {
            System.out.print("Enter a fruit: ");
            fruits[i] = foodScanner.nextLine();
        }

        for(String fruit: fruits) {
            System.out.println(fruit);
        }
    }

}


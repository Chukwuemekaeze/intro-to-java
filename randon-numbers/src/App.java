import java.util.Random;

public class App {
    public static void main(String[] args) {

        Random random = new Random();

        int number1 = random.nextInt(1,7);
        int number2 = random.nextInt(1,7);
        int number3 = random.nextInt(1,7);

        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);

        System.out.println();

        double number4 = random.nextDouble();
        double number5 = random.nextDouble();
        double number6 = random.nextDouble();

        System.out.println(number4);
        System.out.println(number5);
        System.out.println(number6);

        System.out.println();


        boolean isHeads = random.nextBoolean();

        if (isHeads) {
            System.out.println("Heads");
        } else {
            System.out.println("Tails");
        }

    }
}




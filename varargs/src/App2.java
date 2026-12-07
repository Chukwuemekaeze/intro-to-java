public class App2 {
    public static void main(String[] args) {
        System.out.println(average(1, 2, 3, 4, 5));
    }

    static double average(int... numbers) {
        if (numbers.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return (double) sum / numbers.length;
    }
}

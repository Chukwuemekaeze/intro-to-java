public class App {
    public static void main(String[] args) throws Exception {
        System.out.println(add(1, 2, 3, 4, 5));
    }

    static int add(int... numbers) {
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }
}

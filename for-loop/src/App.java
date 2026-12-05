public class App {
    public static void main(String[] args) throws Exception {
        int start = 10;

        for(int i = start; i > 0; i--) {
            System.out.println(i);
            Thread.sleep(1000); // Wait for 1 second

        }

        System.out.println("Happy New Year!");
    }
}

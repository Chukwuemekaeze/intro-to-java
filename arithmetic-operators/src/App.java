public class App {
    public static void main(String[] args) {
        // Arithmetic operators

        int x = 10; int a = 5; int m = 2;
        int y = 2;  int b = 3; int n = 4;
        

        x += y; // x = x + y
        a -= b; // x = x - y
        n *= m; // x = x * y
        System.out.println("x += y: " + x);
        System.out.println("a -= b: " + a);
        System.out.println("n *= m: " + n);

        // Operator precedence [P-E-M-D-A-S]

        double result = 3 + 4 * (7-5) / 2.0;
        System.out.println("Result: " + result);
    }
}

public class App {

    int x = 30; // class variable
    
    
    public static void main(String[] args) throws Exception {
        int x = 10; // local variable
        System.out.println(x);

        doSomething();
    }

    static void doSomething() {
        int x = 20; // local variable
        System.out.println(x);
    }
}

public class App2 {
    public static void main(String[] args) {
        
        String[][] dial ={
            {"1", "2", "3"},
            {"4", "5", "6"},
            {"7", "8", "9"},
            {"*", "0", "#"}
        };


        for (String[] row : dial) {
            for (String key : row) {
                System.out.print(key + " ");
            }
            System.out.println();
        }
    }
}

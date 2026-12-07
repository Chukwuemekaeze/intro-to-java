public class App {
    public static void main(String[] args) throws Exception {
        String[][] groceries = {
            {"Apples", "Bananas", "Oranges"},
            {"Milk", "Cheese", "Yogurt"},
            {"Bread", "Rice", "Pasta"}
        };

        groceries[0][1] = "Grapes"; 

        for (String[] foods : groceries) {
            for (String food : foods) {
                System.out.print(food + " ");
            }
            System.out.println();
        }
    }
}

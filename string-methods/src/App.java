public class App {
    public static void main(String[] args) {
        
        String name = "Emeka";

        int length = name.length();
        char letter = name.charAt(0);
        int index = name.indexOf("k");
        int lastIndex = name.lastIndexOf("e");
        String upperCaseName = name.toUpperCase();
        String lowerCaseName = name.toLowerCase();

        System.out.println("Length of the name: " + length);
        System.out.println("First letter of the name: " + letter);
        System.out.println("Index of 'k' in the name: " + index);
        System.out.println("Last index of 'e' in the name: " + lastIndex);
        System.out.println("Name in lowercase: " + lowerCaseName);
        System.out.println("Name in uppercase: " + upperCaseName);
        System.out.println(name.isEmpty());

    }
}

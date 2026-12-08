public class App {
    public static void main(String[] args) throws Exception {
        Animal myAnimal = new Animal();  // Create an Animal object
        Dog myDog = new Dog();  // Create a Dog object
        Cat myCat = new Cat();  // Create a Cat object

        myAnimal.makeSound();  // Outputs "Animal makes a sound"
        myDog.makeSound();     // Outputs "Woof"
        myCat.makeSound();     // Outputs "Meow"
    }
}

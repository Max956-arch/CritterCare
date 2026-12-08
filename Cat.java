// Example of Inheritance because Cat is a subclass of CritterCare, so it inherits all the attributes and methods of CritterCare. 
// Cat can also override the methods of CritterCare to provide its own implementation, such as the makeSound(), feed(), and play() methods.
public class Cat extends CritterCare {

    // Constructor for Cat class that calls the constructor of the superclass CritterCare
    public Cat(String name) {
        super(name);
    }

    // Override the makeSound() method to provide a specific implementation for Cat
    @Override
    public String makeSound() {
        return "Meow! I love playing with yarn!";
    }

    // Override the play() method to provide a specific implementation for Cat
    @Override
    public void play() {
        super.play();
    }
}
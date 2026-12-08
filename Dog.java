// Example of Inheritance because Dog is a subclass of CritterCare, so it inherits all the attributes and methods of CritterCare. 
// Dog can also override the methods of CritterCare to provide its own implementation, such as the makeSound(), feed(), and play() methods.
public class Dog extends CritterCare {

    // Constructor for Dog class that calls the constructor of the superclass CritterCare
    public Dog(String name) {
        super(name);
    }

    // Override the makeSound() method to provide a specific implementation for Dog
    @Override
    public String makeSound() {
        return "Woof! I love playing fetch!";
    }

    // Override the play() method to provide a specific implementation for Dog
    @Override
    public void play() {
        super.play();
    }
}
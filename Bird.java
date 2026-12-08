// Example of Inheritance because Bird is a subclass of CritterCare, so it inherits all the attributes and methods of CritterCare. 
// Bird can also override the methods of CritterCare to provide its own implementation, such as the makeSound(), feed(), and play() methods.
public class Bird extends CritterCare {

    // Constructor for Bird class that calls the constructor of the superclass CritterCare
    public Bird(String name) {
        super(name);
    }

    // Override the makeSound() method to provide a specific implementation for Bird
    @Override
    public String makeSound() {
        return "Tweet! I love singing in the trees!";
    }

    // Override the play() method to provide a specific implementation for Bird
    @Override
    public void play() {
        super.play();
    }
}
// This is an example of Abstraction because CritterCare is an abstract class that defines the common attributes and methods for all pets.
// But it cannot be instantiated on its own, it can only be used as a base class for other classes like Dog, Cat, and Bird.
public abstract class CritterCare {

    // Feature 2: Attributes for the pet's stats
    private String name;
    private int hunger;
    private int energy;
    private int happiness;
    private int cleanliness;

    // Feature 3: Constructor to initialize the pet's stats
    public CritterCare(String name) {
        // Initialize the pet's name and set default values for its stats
        this.name = name;
        hunger = 70;
        energy = 70;
        happiness = 70;
        cleanliness = 70;
    }

    // Feature 4: Getters for the pet's stats
    // These methods allow other classes to access the private attributes of the pet without directly modifying them, which is an example of Encapsulation.
    public String getName() {
        return name;
    }

    public int getHunger() {
        return hunger;
    }

    public int getEnergy() {
        return energy;
    }

    public int getHappiness() {
        return happiness;
    }

    public int getCleanliness() {
        return cleanliness;
    }

    // Feature 5: Methods to modify the pet's stats
    public void feed() {
        hunger = Math.min(100, hunger + 20);
        happiness = Math.min(100, happiness + 5);
    }

    public void play() {
        happiness = Math.min(100, happiness + 15);
        energy = Math.max(0, energy - 10);
    }

    public void sleep() {
        energy = Math.min(100, energy + 25);
    }

    public void bathe() {
        cleanliness = Math.min(100, cleanliness + 20);
    }

    public void decreaseStats() {
        hunger = Math.max(0, hunger - 2);
        energy = Math.max(0, energy - 1);
        cleanliness = Math.max(0, cleanliness - 1);
    }

    // Feature 6: Abstract method for making a sound
    public abstract String makeSound();
}
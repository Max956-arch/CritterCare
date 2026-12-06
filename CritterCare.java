public abstract class CritterCare {

    private String name;
    private int hunger;
    private int energy;
    private int happiness;
    private int cleanliness;

    public CritterCare(String name) {
        this.name = name;
        hunger = 70;
        energy = 70;
        happiness = 70;
        cleanliness = 70;
    }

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

    public abstract String makeSound();
}
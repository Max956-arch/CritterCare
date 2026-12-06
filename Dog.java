public class Dog extends CritterCare {

    public Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Woof! I love playing fetch!";
    }

    @Override
    public void play() {
        super.play();
    }
}
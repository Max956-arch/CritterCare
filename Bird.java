public class Bird extends CritterCare {

    public Bird(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Tweet! I love singing in the trees!";
    }

    @Override
    public void play() {
        super.play();
    }
}
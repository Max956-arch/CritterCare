public class Cat extends CritterCare {

    public Cat(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Meow! I love playing with yarn!";
    }

    @Override
    public void play() {
        super.play();
    }
}
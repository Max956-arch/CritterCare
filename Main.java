import javax.swing.JOptionPane;


public class Main {

    public static void main(String[] args) {

        String[] options = {"Dog", "Cat", "Bird"};

        String choice = (String) JOptionPane.showInputDialog(
            null,
            "Choose a Pet",
            "Pet Selection",
            JOptionPane.PLAIN_MESSAGE,
            null,
            options,
            options[0]);

        String petName = JOptionPane.showInputDialog("Enter the name of your pet:");

        CritterCare pet;

        switch (choice) {

            case "Cat":
                pet = new Cat(petName);
                break;

            case "Bird":
                pet = new Bird(petName);
                break;

            default:
                pet = new Dog(petName);
        }

        PetGUI gui = new PetGUI(pet);
        gui.setVisible(true);
    }
}
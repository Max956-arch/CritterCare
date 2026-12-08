import javax.swing.JOptionPane;


public class Main {

    // The main method serves as the entry point for the virtual pet application. It allows the user to select a pet type (Dog, Cat, or Bird) and enter a name for their pet. 
    // Based on the user's selection, an instance of the corresponding subclass (Dog, Cat, or Bird) 
    // Is created and passed to the PetGUI class to display the graphical user interface for interacting with the pet.
    public static void main(String[] args) {

        // Prompt the user to select a pet type and enter a name for their pet using JOptionPane dialogs
        String[] options = {"Dog", "Cat", "Bird"};

        // This is an example of Polymorphism because the variable choice is of type String.
        String choice = (String) JOptionPane.showInputDialog(
            null,
            "Choose a Pet",
            "Pet Selection",
            JOptionPane.PLAIN_MESSAGE,
            null,
            options,
            options[0]);

        // Prompt the user to enter a name for their pet using a JOptionPane input dialog
        String petName = JOptionPane.showInputDialog("Enter the name of your pet:");

        // This is an example of Polymorphism because the variable pet is of type CritterCare. 
        // But it can refer to objects of different subclasses (Dog, Cat, or Bird) at runtime.
        CritterCare pet;

        // This is an example of Encapsulation because the attributes of the pet (name, hunger, energy, happiness, cleanliness) 
        // Are private and can only be accessed or modified through public methods (getters and setters) defined in the CritterCare class.
        switch (choice) {

            // Sets the pet variable to a new instance of the selected subclass (Dog, Cat, or Bird) based on the user's choice.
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

// Future features that I could have if I had more time include:
// // Save / Load System
// // Pet Images and Animations
// // Health and Aging System
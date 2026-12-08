import java.awt.*;
import java.io.File;
import javax.swing.*;

// This class represents the GUI for the virtual pet application. It allows the user to interact with their pet and view its stats in a user-friendly manner.
public class PetGUI extends JFrame {

    private CritterCare pet;

    // Feature 1: Advanced GUI components for displaying pet stats
    private JProgressBar hungerBar;
    private JProgressBar happinessBar;
    private JProgressBar energyBar;
    private JProgressBar cleanlinessBar;

    // Feature 5: Text area for displaying messages to the user
    private JTextArea output;

    // Feature 6: Constructor to initialize the GUI with the pet's stats
    public PetGUI(CritterCare pet) {

        
        this.pet = pet;

        // Set up the GUI
        // Example of Abstraction because the user does not need to know how the GUI is implemented, they just need to know how to interact with it.\
        // Example of Inheritance because PetGUI is a subclass of JFrame, so it inherits all the attributes and methods of JFrame.
        setTitle("Virtual Pet");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create a panel for the pet's stats
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(4, 2));

        // Parameters for the progress bars are set to a range of 0 to 100, which corresponds to the pet's stat values. 
        // The progress bars will visually represent the pet's current stats, allowing the user to easily monitor their pet's well-being.
        hungerBar = new JProgressBar(0, 100);
        energyBar = new JProgressBar(0, 100);
        happinessBar = new JProgressBar(0, 100);
        cleanlinessBar = new JProgressBar(0, 100);

        // Set the initial values of the progress bars to the pet's current stats
        statsPanel.add(new JLabel("Hunger:"));
        statsPanel.add(hungerBar);

        statsPanel.add(new JLabel("Energy:"));
        statsPanel.add(energyBar);

        statsPanel.add(new JLabel("Happiness:"));
        statsPanel.add(happinessBar);

        statsPanel.add(new JLabel("Cleanliness:"));
        statsPanel.add(cleanlinessBar);

        // Add the stats panel to the top of the GUI
        add(statsPanel, BorderLayout.NORTH);

        // Create a text area for displaying messages to the user
        output = new JTextArea();
        output.setEditable(false);

        // Add the text area to the center of the GUI, wrapped in a scroll pane for better usability
        add(new JScrollPane(output), BorderLayout.CENTER);

        // Create a panel for the buttons
        JPanel buttonPanel = new JPanel();

        // Create buttons for interacting with the pet
        JButton feedButton = new JButton("Feed");
        JButton playButton = new JButton("Play");
        JButton sleepButton = new JButton("Sleep");
        JButton bathButton = new JButton("Bath");
        JButton soundButton = new JButton("Sound");
        JButton helpButton = new JButton("Help");

        // Add the buttons to the button panel
        buttonPanel.add(feedButton);
        buttonPanel.add(playButton);
        buttonPanel.add(sleepButton);
        buttonPanel.add(bathButton);
        buttonPanel.add(soundButton);
        buttonPanel.add(helpButton);

        // Add the button panel to the bottom of the GUI
        add(buttonPanel, BorderLayout.SOUTH);

        // Add action listeners to the buttons to perform actions on the pet and update the GUI accordingly
        // This is also known as event driven programming, where the program responds to user actions (events) such as button clicks.
        feedButton.addActionListener(e -> {
            pet.feed();
            output.append("You fed " + pet.getName() + ".\n");
            updateBars();
        });

        // Feature 5: Play button to play with the pet and update its happiness and energy stats
        playButton.addActionListener(e -> {
            pet.play();
            output.append("You played with " + pet.getName() + ".\n");
            updateBars();
        });

        // Feature 5: Sleep button to make the pet sleep and update its energy stat
        sleepButton.addActionListener(e -> {
            pet.sleep();
            output.append(pet.getName() + " is sleeping.\n");
            updateBars();
        });

        // Feature 5: Bath button to clean the pet and update its cleanliness stat
        bathButton.addActionListener(e -> {
            pet.bathe();
            output.append("You gave " + pet.getName() + " a bath.\n");
            updateBars();
        });

        // Feature 6: Sound button to make the pet produce its unique sound
        soundButton.addActionListener(e -> {
            output.append(pet.makeSound() + "\n");
        });

        // Feature 7: Help button to open a help.html file in the default web browser
        helpButton.addActionListener(e -> {
            try {
                Desktop.getDesktop().browse(new File("help.html").toURI());
            }
            catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Feature 2: Stat decrease
        // This will update the pet's stats every time the user interacts with the GUI
        updateBars();

        // Feature 3: Timer for stat decrease
        // This will decrease the pet's stats every 3 seconds
        Timer timer = new Timer(3000, e -> {
            pet.decreaseStats();
            updateBars();
        });

        // Start the timer
        timer.start();
    }

    // Feature 4: Update the progress bars to reflect the pet's current stats
    private void updateBars() {
        hungerBar.setValue(pet.getHunger());
        energyBar.setValue(pet.getEnergy());
        happinessBar.setValue(pet.getHappiness());
        cleanlinessBar.setValue(pet.getCleanliness());
    }
}
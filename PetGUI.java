import java.awt.*;
import java.io.File;
import javax.swing.*;

public class PetGUI extends JFrame {

    private CritterCare pet;

    private JProgressBar hungerBar;
    private JProgressBar happinessBar;
    private JProgressBar energyBar;
    private JProgressBar cleanlinessBar;

    private JTextArea output;

    public PetGUI(CritterCare pet) {

        this.pet = pet;

        setTitle("Virtual Pet");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(4, 2));

        hungerBar = new JProgressBar(0, 100);
        energyBar = new JProgressBar(0, 100);
        happinessBar = new JProgressBar(0, 100);
        cleanlinessBar = new JProgressBar(0, 100);

        statsPanel.add(new JLabel("Hunger:"));
        statsPanel.add(hungerBar);

        statsPanel.add(new JLabel("Energy:"));
        statsPanel.add(energyBar);

        statsPanel.add(new JLabel("Happiness:"));
        statsPanel.add(happinessBar);

        statsPanel.add(new JLabel("Cleanliness:"));
        statsPanel.add(cleanlinessBar);

        add(statsPanel, BorderLayout.NORTH);

        output = new JTextArea();
        output.setEditable(false);

        add(new JScrollPane(output), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton feedButton = new JButton("Feed");
        JButton playButton = new JButton("Play");
        JButton sleepButton = new JButton("Sleep");
        JButton bathButton = new JButton("Bath");
        JButton soundButton = new JButton("Sound");
        JButton helpButton = new JButton("Help");

        buttonPanel.add(feedButton);
        buttonPanel.add(playButton);
        buttonPanel.add(sleepButton);
        buttonPanel.add(bathButton);
        buttonPanel.add(soundButton);
        buttonPanel.add(helpButton);

        add(buttonPanel, BorderLayout.SOUTH);

        feedButton.addActionListener(e -> {
            pet.feed();
            output.append("You fed " + pet.getName() + ".\n");
            updateBars();
        });

        playButton.addActionListener(e -> {
            pet.play();
            output.append("You played with " + pet.getName() + ".\n");
            updateBars();
        });

        sleepButton.addActionListener(e -> {
            pet.sleep();
            output.append(pet.getName() + " is sleeping.\n");
            updateBars();
        });

        bathButton.addActionListener(e -> {
            pet.bathe();
            output.append("You gave " + pet.getName() + " a bath.\n");
            updateBars();
        });

        soundButton.addActionListener(e -> {
            output.append(pet.makeSound() + "\n");
        });

        helpButton.addActionListener(e -> {
            try {
                Desktop.getDesktop().browse(new File("help.html").toURI());
            }
            catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        updateBars();

        Timer timer = new Timer(3000, e -> {
            pet.decreaseStats();
            updateBars();
        });

        timer.start();
    }

    private void updateBars() {
        hungerBar.setValue(pet.getHunger());
        energyBar.setValue(pet.getEnergy());
        happinessBar.setValue(pet.getHappiness());
        cleanlinessBar.setValue(pet.getCleanliness());
    }
}
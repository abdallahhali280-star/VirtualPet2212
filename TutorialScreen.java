import javax.swing.*;
import java.awt.*;
import java.awt.Image;

/**
 * Tutorial GUI window that cycles through tutorial screenshots.
 */
public class TutorialScreen extends JFrame {
    private JLabel imageLabel;
    private JLabel descriptionLabel;
    private JButton nextButton, prevButton, exitButton;
    private int currentIndex = 0;

    private final String[] tutorialImages = {
            "images/tutorial1.png",
            "images/tutorial2.png",
            "images/tutorial3.png",
            "images/tutorial4.png",
            "images/tutorial4.png",
            "images/tutorial4.png",
            "images/tutorial5.png",
            "images/HamsterAngry.png",
            "images/HamsterDead.png",
            "images/HamsterHungry.png",
            "images/HamsterSleep.png",
            "images/tutorial7.png",
            "images/tutorial8.png",
            "images/tutorial9.png",
            "images/tutorial6.png",
            ""
    };

    private final String[] tutorialDescriptions = {
        "<html>Welcome to our home page where you have options to start a new game, load a previous game,check out the tutorial, edit parental controls, and exit the game.</html>",
        "<html>When you select 'Start a New Game', you must select a pet and name it. <br>Hit Confirm and Save.</html>",
        "<html>It should then lead you to this pop up message.</html>",
        "<html>Here you have the game screen with options to 'Put Pet to Sleep', 'Feed pet', 'Give Pet aGift', 'Take Pet to Vet', 'Exercise Pet', 'Open Inventory' and 'Open Shop'. You must usethese options accordingly to maintain your pet. The bars on the left keep track of Health, Sleepiness, Hunger, and Happiness of your pet.</html>",
        "<html>Be careful, if you do not tend to your pets needs, the health bar will drop and once it reaches 0% your pet will die and you will lose the game.</hmtl>",
        "<html>You also have access to a mini game in which a poop will occasionally pop up on your screen. Clicking on the poop will reward you with 2 coins which you can use in the shop.</html>",
        "This pop up message will show up if your pet ends up dead.",
        "Your pet is ANGRY",
        "Your pet is DEAD",
        "Your pet is HUNGRY",
        "Your pet is ASLEEP",
        "Your food inventory is where you select which foods to feed your pet.",
        "Your gift inventory is where you select which gifts to gift your pet.",
        "The shop is for you to use your earned coins to buy items, food items, and gift items for your pet.",
        "<html>In the parental controls, you have access to restrict start and end of playing time, view total and average playing time, save and reset stats, and revive a pet.</html>",
        "That's all for the Tutorial. Your pet is waiting on you!"
    };
  

    public TutorialScreen() {
        setTitle("Game Tutorial");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);
        imageLabel.setPreferredSize(new Dimension(800, 450));

        descriptionLabel = new JLabel("", SwingConstants.CENTER);
        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        updateImage();

        nextButton = new JButton("Next");
        prevButton = new JButton("Back");
        exitButton = new JButton("Close");

        nextButton.addActionListener(e -> {
            if (currentIndex < tutorialImages.length - 1) {
                currentIndex++;
                updateImage();
            }
        });

        prevButton.addActionListener(e -> {
            if (currentIndex > 0) {
                currentIndex--;
                updateImage();
            }
        });

        exitButton.addActionListener(e -> dispose());

        JPanel controlPanel = new JPanel();
        controlPanel.add(prevButton);
        controlPanel.add(nextButton);
        controlPanel.add(exitButton);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(imageLabel, BorderLayout.CENTER);
        centerPanel.add(descriptionLabel, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void updateImage() {
        ImageIcon rawIcon = new ImageIcon(getClass().getResource(tutorialImages[currentIndex]));
        java.awt.Image scaledImage = rawIcon.getImage().getScaledInstance(800, 450, Image.SCALE_SMOOTH);
        imageLabel.setIcon(new ImageIcon(scaledImage));
        descriptionLabel.setText(tutorialDescriptions[currentIndex]);
    }

    public static void main(String[] args) {
        new TutorialScreen();
    }
}
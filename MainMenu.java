import javax.swing.*;
import java.awt.*;
import java.awt.Image;

public class MainMenu {
    public static void main(String[] args) {
        JFrame frame = new JFrame("PetCare Quest");
        frame.setSize(1200, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel titleLabel = new JLabel("Welcome to Virtual Petcare Quest!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Verdana", Font.BOLD, 70));
        frame.add(titleLabel, BorderLayout.NORTH);
        frame.getContentPane().setBackground(Color.yellow);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1, 20, 20));

        JButton newgameButton = new JButton("Start a New Game");
        newgameButton.addActionListener(e -> {
            new NewGameScreen();
            frame.dispose();
        });

        JButton loadgameButton = new JButton("Load Game");
        loadgameButton.addActionListener(e -> {
            Player player = new Player();
            new LoadGame(player);
            frame.dispose();
        });

        JButton tutorialButton = new JButton("Tutorial");
        tutorialButton.addActionListener(e -> new TutorialScreen());

        JButton parentcontrolButton = new JButton("Parental Control");
        JButton exitButton = new JButton("Exit");

        buttonPanel.add(newgameButton);
        buttonPanel.add(loadgameButton);
        buttonPanel.add(tutorialButton);
        buttonPanel.add(parentcontrolButton);
        buttonPanel.add(exitButton);

        exitButton.addActionListener(e -> {
            System.exit(0);
        });

        buttonPanel.setBackground(new Color(180, 50, 100));
        buttonPanel.setPreferredSize(new Dimension(300, 200));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);

        JPanel imagePanel = new JPanel(new GridLayout(1, 2, 5, 5));
        imagePanel.setOpaque(false);
        String[] imagePaths = {"images/CatNormal.png", "images/DogNormal.png"};
        for (String path : imagePaths) {
            ImageIcon icon = new ImageIcon(MainMenu.class.getResource("/" + path)); // Adjusted for resources
            Image img = icon.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(img));
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            imageLabel.setVerticalAlignment(SwingConstants.NORTH);
            imagePanel.add(imageLabel);
            imagePanel.setOpaque(false);
        }

        ImageIcon petIcon = new ImageIcon(MainMenu.class.getResource("/images/HamsterNormal.png")); // Adjusted for resources
        Image petImg = petIcon.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
        JLabel petImageLabel = new JLabel(new ImageIcon(petImg));
        petImageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        petImageLabel.setOpaque(false);

        centerPanel.add(imagePanel, BorderLayout.NORTH);
        centerPanel.add(petImageLabel, BorderLayout.SOUTH);

        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.WEST);

        // Create the info label with team details
        JLabel infoLabel = new JLabel("<html>Developers: Abdullahi, Morad, Ryan, Johnny, Ethan<br>Team #: 82 | Winter 2025<br>CS2212 - Western University</html>");
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        infoLabel.setForeground(Color.BLACK);

        // Add the label to the BOTTOM (footer)
        frame.add(infoLabel, BorderLayout.SOUTH);

        parentcontrolButton.addActionListener(e -> {
		    Game game = Game.getInstance();

		    // Only start game if it hasn’t already started
		    if (!game.isRunning()) {
		        Parent parent = new Parent("parent");
		        game.startGame(parent);
		    }

		    Player player = game.getPlayer();
		    Parent parent = game.getParent();
		    if (parent == null) {
		        parent = new Parent("parent");
		    }

		    new ParentalControl(parent, player, game);
		});

        frame.setVisible(true);
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NewGameScreen extends JFrame {

    private JTextField petNameField;
    private PetType selectedType;

    public NewGameScreen() {
        setTitle("Choose Your Pet");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Select a Pet and Name It", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        mainPanel.add(title, BorderLayout.NORTH);

        JPanel petsPanel = new JPanel(new GridLayout(1, 3, 10, 10));

        // Dog
        ImageIcon dogIcon = new ImageIcon(getClass().getResource("/images/DogNormal.png")); // Changed to use resources
        JButton dogButton = new JButton("Dog", dogIcon);
        dogButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        dogButton.setHorizontalTextPosition(SwingConstants.CENTER);
        dogButton.addActionListener(e -> selectedType = PetType.DOG);
        petsPanel.add(dogButton);

        // Cat
        ImageIcon catIcon = new ImageIcon(getClass().getResource("/images/CatNormal.png")); // Changed to use resources
        JButton catButton = new JButton("Cat", catIcon);
        catButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        catButton.setHorizontalTextPosition(SwingConstants.CENTER);
        catButton.addActionListener(e -> selectedType = PetType.CAT);
        petsPanel.add(catButton);

        // Hamster
        ImageIcon hamsterIcon = new ImageIcon(getClass().getResource("/images/HamsterNormal.png")); // Changed to use resources
        JButton hamsterButton = new JButton("Hamster", hamsterIcon);
        hamsterButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        hamsterButton.setHorizontalTextPosition(SwingConstants.CENTER);
        hamsterButton.addActionListener(e -> selectedType = PetType.HAMSTER);
        petsPanel.add(hamsterButton);

        mainPanel.add(petsPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.add(new JLabel("Enter Pet Name:"));
        petNameField = new JTextField(15);
        bottomPanel.add(petNameField);

        JButton confirmButton = new JButton("Confirm and Start");
        confirmButton.addActionListener(new ConfirmListener());
        bottomPanel.add(confirmButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private class ConfirmListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = petNameField.getText().trim();
            if (selectedType == null || name.isEmpty()) {
                JOptionPane.showMessageDialog(NewGameScreen.this,
                        "Please select a pet type and enter a name.",
                        "Missing Info", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Pet newPet = new Pet(selectedType, name);
            SaveSlot newSlot = new SaveSlot(selectedType, name);

            Parent oldParent = Game.getInstance().getParent();
            if (oldParent == null) {
                oldParent = new Parent("default"); // fallback to prevent null reset
            }

            Game.resetInstance();
            Game game = Game.getInstance();

            if (!game.isRunning()) {
                game.startGame(oldParent); // now we always start with a parent
            }


            JOptionPane.showMessageDialog(NewGameScreen.this,
                    "Pet created and saved! Starting game screen...",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            dispose(); // Close the new game screen

            new PetGameScreen(newSlot); // Start gameplay
        }
    }

}

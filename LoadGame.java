import javax.swing.*;
import java.awt.*;
import java.io.File;


public class LoadGame extends JFrame {
    private Player player;

    public LoadGame(Player player) {
        this.player = player;

        setTitle("Load Game");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Create buttons for each slot
        for (int i = 1; i <= 3; i++) {
            int slotNum = i;
            JButton button = new JButton("Load Save Slot " + slotNum);
            button.addActionListener(e -> loadSaveSlot("save" + slotNum + ".json"));
            panel.add(button);
        }

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            dispose();                    // close LoadGame
            MainMenu.main(null);         // reopen MainMenu
        });

        panel.add(backButton);

        add(panel);
        setVisible(true);
    }

    private void loadSaveSlot(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "No saved game found in " + filename, "Load Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Game game = Game.getInstance();  
        game.startGame();                

        int slotIndex = Integer.parseInt(filename.replaceAll("[^0-9]", "")) - 1;
        game.loadGame(slotIndex);        

        JOptionPane.showMessageDialog(this, "Game loaded successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        new PetGameScreen();             // uses active slot
        dispose();
    }



    

}

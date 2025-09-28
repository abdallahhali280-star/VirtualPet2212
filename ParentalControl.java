import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ParentalControl extends JFrame {

    private Parent parent;
    private Player player;
    
    

    private JTextField passwordField;
    private JTextField startTimeField;
    private JTextField endTimeField;
    private JCheckBox enableRestrictionBox;
    private JLabel totalPlayLabel;
    private JLabel avgPlayLabel;
    private Game game;

    public ParentalControl(Parent parent, Player player, Game game) {
        this.parent = parent;
        this.player = player;
        this.game = game;
        

        setTitle("Parental Controls");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initializeUI();
        setVisible(true);
    }

    private void initializeUI() {
        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 10));

        // Password
        panel.add(new JLabel("Parent Password:"));
        passwordField = new JTextField();
        panel.add(passwordField);

        // Start time
        panel.add(new JLabel("Allowed Start Time (HH:mm):"));
        startTimeField = new JTextField();
        panel.add(startTimeField);

        // End time
        panel.add(new JLabel("Allowed End Time (HH:mm):"));
        endTimeField = new JTextField();
        panel.add(endTimeField);

        // Restriction toggle
        enableRestrictionBox = new JCheckBox("Enable Time Restriction");
        panel.add(enableRestrictionBox);
        panel.add(new JLabel()); // filler

        // Labels
        totalPlayLabel = new JLabel("Total Play Time: 0 minutes");
        avgPlayLabel = new JLabel("Average Session: 0 minutes");
        panel.add(totalPlayLabel);
        panel.add(avgPlayLabel);

        // Buttons
        JButton saveButton = new JButton("Save Settings");
        saveButton.addActionListener(e -> saveSettings());
        panel.add(saveButton);

        JButton resetButton = new JButton("Reset Stats");
        resetButton.addActionListener(e -> resetStats());
        panel.add(resetButton);

        JButton reviveButton = new JButton("Revive Pet");
        reviveButton.addActionListener(e -> {
            String[] slots = {"1", "2", "3"};
            String selectedSlot = (String) JOptionPane.showInputDialog(
                    this,
                    "Select a save slot to revive the pet:",
                    "Choose Slot",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    slots,
                    slots[0]
            );

            if (selectedSlot == null) return; // Cancelled

            String password = passwordField.getText();
            int slotIndex = Integer.parseInt(selectedSlot) - 1;

            if (!parent.checkPassword(password)) {
                JOptionPane.showMessageDialog(this, "Wrong password!");
                return;
            }

            // Call the Game method to revive the pet in the chosen slot
            game.parentRevivePet(slotIndex, password);
            JOptionPane.showMessageDialog(this, "Revive request sent. Check logs/output for confirmation.");
        });


        panel.add(reviveButton);



        JButton closeButton = new JButton("Back");
        closeButton.addActionListener(e -> dispose());
        panel.add(closeButton);

        add(panel);
    }

    private void saveSettings() {
        String password = passwordField.getText();
        if (!parent.checkPassword(password)) {
            JOptionPane.showMessageDialog(this, "Wrong password!");
            return;
        }

        try {
            LocalTime start = LocalTime.parse(startTimeField.getText(), DateTimeFormatter.ofPattern("HH:mm"));
            LocalTime end = LocalTime.parse(endTimeField.getText(), DateTimeFormatter.ofPattern("HH:mm"));

            parent.setAllowedTimes(start, end);
            if (enableRestrictionBox.isSelected()) parent.enableTimeRestriction();
            else parent.disableTimeRestriction();

            JOptionPane.showMessageDialog(this, "Settings saved successfully!");
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid time format! Use HH:mm (e.g. 14:30)");
        }
    }

    private void resetStats() {
        String password = passwordField.getText();
        if (!parent.checkPassword(password)) {
            JOptionPane.showMessageDialog(this, "Wrong password!");
            return;
        }
        parent.resetPlaytimeStats(player);
        updateStatsLabels();
    }

   

    private void updateStatsLabels() {
        long total = parent.getTotalPlaytime(player).toMinutes();
        long avg = parent.getAveragePlaytime(player).toMinutes();
        totalPlayLabel.setText("Total Play Time: " + total + " minutes");
        avgPlayLabel.setText("Average Session: " + avg + " minutes");
    }
    
    


}

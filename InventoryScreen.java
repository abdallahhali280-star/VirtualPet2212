import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Inventory GUI that displays available gifts and food with navigation.
 */
public class InventoryScreen extends JFrame {
    private Inventory inventory;
    private JPanel itemPanel;
    private JComboBox<String> categorySelector;
    private PetGameScreen parentScreen;

    public InventoryScreen(Inventory inventory, PetGameScreen parentscreen) {
        this.inventory = inventory;
        this.parentScreen = parentscreen;

        setTitle("Inventory");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] categories = {"Food", "Gift", "Regular"};
        categorySelector = new JComboBox<>(categories);
        categorySelector.addActionListener(e -> refreshItems());

        itemPanel = new JPanel();
        itemPanel.setLayout(new GridLayout(0, 2, 10, 10));

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(categorySelector, BorderLayout.NORTH);
        wrapper.add(new JScrollPane(itemPanel), BorderLayout.CENTER);

        add(wrapper);
        refreshItems();
        setVisible(true);

        JButton backButton = new JButton("Back to Game");
        backButton.addActionListener(e -> {
            dispose();
            if (parentScreen != null) {
                parentScreen.setVisible(true);
            }
        });

        wrapper.add(backButton, BorderLayout.SOUTH);
    }

    private void refreshItems() {
        itemPanel.removeAll();

        String selectedCategory = (String) categorySelector.getSelectedItem();
        List<Item> filteredItems = inventory.getItems().stream()
                .filter(item -> (selectedCategory.equals("Food") && item instanceof FoodItem) ||
                                 (selectedCategory.equals("Gift") && item instanceof GiftItem) ||
                                 (selectedCategory.equals("Regular") && !(item instanceof FoodItem) && !(item instanceof GiftItem)))
                .collect(Collectors.toList());

        if (filteredItems.isEmpty()) {
            itemPanel.add(new JLabel("No " + selectedCategory.toLowerCase() + " items."));
        } else {
            for (Item item : filteredItems) {
                JLabel itemLabel = new JLabel(item.getName() + " (x" + item.getQuantity() + ")");
                JButton useButton = new JButton("Use");

                useButton.addActionListener(e -> {
                    item.setQuantity(1);
                    boolean removed = inventory.removeItem(item);
                    if (removed) {
                        JOptionPane.showMessageDialog(this, "Used one " + item.getName() + ".");
                        refreshItems();
                        revalidate();
                        repaint();
                    }
                });

                itemPanel.add(itemLabel);
                itemPanel.add(useButton);
            }
        }

        itemPanel.revalidate();
        itemPanel.repaint();
    }

    /*public static void main(String[] args) {
        Inventory inventory = new Inventory();
        inventory.addItem(new Item("Sword", "Lame sword", 22, 1));
        inventory.addItem(new Item("Cardboard Sword", "Sick-as-floppy sword", 1999, 100));
        inventory.addItem(new FoodItem("Soup", "Bad, unchunky-soup", 12, 2, 5));
        inventory.addItem(new FoodItem("Water", "Do you not like, know water?", 1, 50, 0));
        inventory.addItem(new FoodItem("Beef Tartare", "For bad people!", 1250, 1, 10000));
        inventory.addItem(new GiftItem("Hearty- back-pat", "To be deployed as needed", 10, 1, 15));
        inventory.addItem(new GiftItem("Something stolen", "An item the shopkeeper took from another player at random.", 255, 1, 50));
        inventory.addItem(new GiftItem("Cardboard box", "For the discerning stealth archer", 25, 1, 150));

        new InventoryScreen(inventory);
    } */
}

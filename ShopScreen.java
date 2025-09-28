import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class ShopScreen extends JFrame {
	private Game game;
	private Shop shop;
	private JPanel shopItemPanel;
	private JComboBox<String> categorySelector;
    private PetGameScreen parentScreen;
    private SaveSlot saveSlot;
    private int coin;
	
	public ShopScreen(Game game, PetGameScreen parentScreen) {
		this.game = game;
		this.parentScreen = parentScreen;
		this.coin = parentScreen.getGame().getPlayer().getActiveSlot().getCoins();
		this.shop = game.getShop();
		
		if (parentScreen != null) {
            this.saveSlot = parentScreen.getGame().getPlayer().getActiveSlot();
        }
		
		setTitle("Shop");
        setSize(400, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        String[] categories = {"All Item", "Food", "Gift"};
        categorySelector = new JComboBox<>(categories);
        categorySelector.addActionListener(e -> refreshShop());

        shopItemPanel = new JPanel();
        shopItemPanel.setLayout(new GridLayout(0, 2, 10, 10));
        
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(categorySelector, BorderLayout.NORTH);
        wrapper.add(new JScrollPane(shopItemPanel), BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Game");
        backButton.addActionListener(e -> dispose());

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(backButton);
        wrapper.add(bottomPanel, BorderLayout.SOUTH);

        add(wrapper);
        refreshShop();
        setVisible(true);	
	}
	
	private void refreshShop() {
		shopItemPanel.removeAll();
		updateCoin();
		String selectedCategory = (String) categorySelector.getSelectedItem();
        List<Item> filteredItems = parentScreen.getGame().getShop().getAvailableItems().stream()
        		.filter(item -> (selectedCategory.equals("All Item") && item instanceof Item) ||
        		(selectedCategory.equals("Food") && item instanceof FoodItem) ||
                        (selectedCategory.equals("Gift") && item instanceof GiftItem))
                .collect(Collectors.toList());

        if (filteredItems.isEmpty()) {
            shopItemPanel.add(new JLabel("No " + selectedCategory.toLowerCase() + " items."));
        } else {
            for (Item item : filteredItems) {
                JLabel itemLabel = new JLabel(item.getName() + " (x" + item.getQuantity() + ")");
                JButton buyButton = new JButton("Buy");
                
                updateCoin();
                buyButton.addActionListener(e -> {
                    shop.purchaseItem(item, saveSlot);
                    if (coin <= 0 || coin - item.getPrice() < 0) {
                        JOptionPane.showMessageDialog(this, "You don't have money!");
                        return;
                    }
                    
                    

                    if (coin - item.getPrice() >= 0) {
                    	game.buyFromShop(item, saveSlot);
                    	JOptionPane.showMessageDialog(this, "You have bought "+item.getName() +"!");
                    	refreshShop();
                    	return;
                    }
                    refreshShop();
                });
                shopItemPanel.add(itemLabel);
                shopItemPanel.add(buyButton);
            }
        }

        shopItemPanel.revalidate();
        shopItemPanel.repaint();
	}
	
	private void updateCoin() {
		this.coin = saveSlot.getCoins();
		return;
	}
    
}

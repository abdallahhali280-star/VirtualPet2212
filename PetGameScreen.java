import javax.swing.*;
import java.awt.*;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;
import java.time.Duration;

/**
 * Game Screen that project the game play
 * Authors: Aldoum Morad, Yi-Cheng Li
 */

public class PetGameScreen extends JFrame {
    private JProgressBar healthBar, sleepBar, hungerBar, happinessBar;
    private JButton sleepButton, feedButton, giftButton, vetButton, exerciseButton, playButton, shopButton, inventoryButton, homeButton, backButton, saveButton;
    private JPanel mainPanel, statsPanel, actionsPanel, miniGamePanel, topPanel;
    private JLabel petLabel, poopLabel, coinLabel, scoreLabel;
    private JButton poopButton;

    private Game game = Game.getInstance();
    private Pet pet;
    private int coinCount;
    private int score;
    private Timer poopSpawnTimer;
    private Timer statTimers;
    private Timer sleepRecoveryTimer;
    private boolean isDead = false;
    private boolean isSleeping = false;

    /**
    * Game screen starter
    */
    public PetGameScreen() {
        Game game = Game.getInstance();
        if (!game.isAllowedToPlay()) {
    	    JOptionPane.showMessageDialog(null,
    	        "You're not allowed to play right now. Please come back during your allowed play time.",
    	        "Access Restricted", JOptionPane.WARNING_MESSAGE);
    	    dispose(); // closes this screen
    	    MainMenu.main(null); // return to main menu
    	    return;
    	}

        if (game.getPlayer().getActiveSlot() == null) {
            JOptionPane.showMessageDialog(null,
                    "No active pet found. Please create or load a pet from the main menu.",
                    "No Pet Found",
                    JOptionPane.WARNING_MESSAGE);

            dispose();

            MainMenu.main(null);

            return;
        }

        this.pet = game.getPlayer().getActiveSlot().getPet();
        this.coinCount = game.getPlayer().getActiveSlot().getCoins();
        this.score = game.getPlayer().getActiveSlot().getScore();

        initializeUI();
    }

    /**
    * Make the pet state normal
    * @param saveSlot activate petgamescreen with saved file
    */
    public PetGameScreen(SaveSlot saveSlot) {
        Game game = Game.getInstance();
    	if (!game.isAllowedToPlay()) {
    	    JOptionPane.showMessageDialog(null,
    	        "You're not allowed to play right now. Please come back during your allowed play time.",
    	        "Access Restricted", JOptionPane.WARNING_MESSAGE);
    	    dispose(); // closes this screen
    	    MainMenu.main(null); // return to main menu
    	    return;
    	}


        game.getPlayer().setActiveSlot(saveSlot);

        this.pet = saveSlot.getPet();
        this.coinCount = saveSlot.getCoins();

        initializeUI();
    }

    /**
    * Initializer of PetGameScreen UI
    */
    private void initializeUI() {
        setTitle("Pet Game Screen");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        ImageIcon background = new ImageIcon(getClass().getResource("images/background1.png"));
        Image bgImage = background.getImage();
        JPanel mainBackgroundPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        mainBackgroundPanel.setLayout(new BorderLayout());

        statsPanel = createStatsPanel();
        actionsPanel = createActionsPanel();
        miniGamePanel = createMiniGamePanel();
        topPanel = createTopPanel();


        if(pet.getPetType().equals(PetType.CAT)) {
            petLabel = new JLabel(new ImageIcon(getClass().getResource("images/CatNormal.png")));
        }else if (pet.getPetType().equals(PetType.DOG)) {
            petLabel = new JLabel(new ImageIcon(getClass().getResource("images/DogNormal.png")));
        }else {
            petLabel = new JLabel(new ImageIcon(getClass().getResource("images/HamsterNormal.png")));
        }

        mainPanel = new JPanel(new BorderLayout());
        mainPanel.setOpaque(false);
        mainPanel.add(petLabel, BorderLayout.CENTER);
        mainPanel.add(miniGamePanel, BorderLayout.EAST);

        mainBackgroundPanel.add(topPanel, BorderLayout.NORTH);
        mainBackgroundPanel.add(statsPanel, BorderLayout.WEST);
        mainBackgroundPanel.add(mainPanel, BorderLayout.CENTER);
        mainBackgroundPanel.add(actionsPanel, BorderLayout.SOUTH);

        setContentPane(mainBackgroundPanel);

        startPoopTimer();
        startStatTimers();

        setVisible(true);
    }

    /**
    * Constructor of stats panel, locate at border west
    */
    private JPanel createStatsPanel() {
        JPanel statsPanel = new JPanel();
        statsPanel.setOpaque(false);
        statsPanel.setLayout(new BorderLayout());

        JPanel barsPanel = new JPanel(new GridLayout(6, 2));
        barsPanel.setOpaque(false);

        barsPanel.add(new JLabel("Health:"));
        healthBar = new JProgressBar(0, 100);
        healthBar.setValue(pet.getHealth());
        healthBar.setStringPainted(true);
        barsPanel.add(healthBar);

        barsPanel.add(new JLabel("Sleep:"));
        sleepBar = new JProgressBar(0, 100);
        sleepBar.setValue(pet.getSleepiness());
        sleepBar.setStringPainted(true);
        barsPanel.add(sleepBar);

        barsPanel.add(new JLabel("Hunger:"));
        hungerBar = new JProgressBar(0, 100);
        hungerBar.setValue(pet.getFullness());
        hungerBar.setStringPainted(true);
        barsPanel.add(hungerBar);

        barsPanel.add(new JLabel("Happiness:"));
        happinessBar = new JProgressBar(0, 100);
        happinessBar.setValue(pet.getHappiness());
        happinessBar.setStringPainted(true);
        barsPanel.add(happinessBar);

        barsPanel.add(new JLabel("Coins:"));
        coinLabel = new JLabel(Integer.toString(coinCount));
        coinLabel.updateUI();
        barsPanel.add(coinLabel);

        barsPanel.add(new JLabel("Score:"));
        scoreLabel = new JLabel(Integer.toString(score));
        scoreLabel.updateUI();
        barsPanel.add(scoreLabel);
        
        
        statsPanel.add(barsPanel, BorderLayout.WEST);
        return statsPanel;
    }

    /**
    * Constructor of actions panel, locate at border south
    */
    private JPanel createActionsPanel() {
        JPanel actionsPanel = new JPanel(new FlowLayout());
        actionsPanel.setOpaque(false);

        sleepButton = new JButton("Put Pet to Sleep");
        feedButton = new JButton("Feed Pet");
        giftButton = new JButton("Give Pet a Gift");
        vetButton = new JButton("Take Pet to Vet");
        exerciseButton = new JButton("Exercise Pet");
        playButton = new JButton("Play with Pet");
        inventoryButton = new JButton("Open Inventory");
        shopButton = new JButton("Open Shop");

        sleepButton.addActionListener(e -> {
            game.putPetToBed();
            if (!isDead && sleepBar.getValue() < 50 && !isSleeping) {
                isSleeping = true;

                updateUI();
                if(pet.getPetType().equals(PetType.CAT)) {
                    updatePetImage("images/CatSleep.png");
                }else if (pet.getPetType().equals(PetType.DOG)) {
                    updatePetImage("images/DogSleep.png");
                }else {
                    updatePetImage("images/HamsterSleep.png");
                }


                sleepRecoveryTimer = new Timer();
                sleepRecoveryTimer.scheduleAtFixedRate(new TimerTask() {
                    public void run() {
                        SwingUtilities.invokeLater(() -> {
                            int current = sleepBar.getValue();
                            if (current < 100) {
                                sleepBar.setValue(Math.min(100, current + 10));
                            }
                            if (sleepBar.getValue() >= 100) {
                                sleepRecoveryTimer.cancel();
                                isSleeping = false;

                                if(pet.getPetType().equals(PetType.CAT)) {
                                    updatePetImage("images/CatNormal.png");
                                }else if (pet.getPetType().equals(PetType.DOG)) {
                                    updatePetImage("images/DogNormal.png");
                                }else {
                                    updatePetImage("images/HamsterNormal.png");
                                }
                            }
                        });
                    }
                }, 0, 20 * 1000);
            }
        });

        feedButton.addActionListener(e -> {
            String foodName = JOptionPane.showInputDialog(this, "Enter food name:");
            if (foodName != null && !foodName.trim().isEmpty()) {
                game.feedPet(foodName);
                hungerBar.setValue(pet.getFullness());
            }
            updateUI();
        });

        giftButton.addActionListener(e -> {
            String giftName = JOptionPane.showInputDialog(this, "Enter gift name:");
            if (giftName != null && !giftName.trim().isEmpty()) {
                game.giveGiftToPet(giftName);
                happinessBar.setValue(pet.getHappiness());
            }
            updateUI();
        });

        vetButton.addActionListener(e -> {
            unsleep();
            game.takePetToVet();
            healthBar.setValue(pet.getHealth());
            updateUI();
        });

        exerciseButton.addActionListener(e -> {
            unsleep();
            game.exercisePet();
            happinessBar.setValue(pet.getHappiness());
            hungerBar.setValue(pet.getFullness());
            updateUI();
        });

        playButton.addActionListener(e -> {
            unsleep();
            game.playWithPet();
            happinessBar.setValue(pet.getHappiness());
            updateUI();
        });

        inventoryButton.addActionListener(e -> {
            updateUI();
            new InventoryScreen(game.getPlayer().getActiveSlot().getInventory(), this);
        });

        shopButton.addActionListener(e -> {
            game.displayShop();
            new ShopScreen(game, this);
        });


        actionsPanel.add(sleepButton);
        actionsPanel.add(feedButton);
        actionsPanel.add(giftButton);
        actionsPanel.add(vetButton);
        actionsPanel.add(exerciseButton);
        actionsPanel.add(playButton);
        actionsPanel.add(inventoryButton);
        actionsPanel.add(shopButton);

        return actionsPanel;
    }

    /**
    * Constructor of top panel, locate at border north
    */
    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        homeButton = new JButton("Home");
        backButton = new JButton("Back");
        saveButton = new JButton("Save Progress");

        homeButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Going to Home...");
            dispose();
            MainMenu.main(null);
        
        });
        backButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Going Back...");
            dispose();
            PetGameScreen.main(null);
        });
        saveButton.addActionListener(e -> {
           
            pet.setHealth(healthBar.getValue());
            pet.setSleepiness(sleepBar.getValue());
            pet.setFullness(hungerBar.getValue());
            pet.setHappiness(happinessBar.getValue());
            pet.updateStats(Duration.ZERO);

            String[] options = {"1", "2", "3"};
            String slot = (String) JOptionPane.showInputDialog(
                    null,
                    "Choose a save slot (1, 2, or 3):",
                    "Save Game",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]);

            if (slot != null) {
                try {
                    int selectedSlot = Integer.parseInt(slot);
                    if (selectedSlot >= 1 && selectedSlot <= 3) {
                        SaveSlot currentSlot = game.getPlayer().getActiveSlot();

                      
                        currentSlot.setCoins(coinCount);
                        currentSlot.setScore(currentSlot.getScore()); 

                        currentSlot.saveToFile("save" + selectedSlot + ".json");
                        JOptionPane.showMessageDialog(null, "Game saved to slot " + selectedSlot + "!");
                        System.out.println("💾 Game saved to save" + selectedSlot + ".json");

                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid slot number.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input.");
                }
            }
        });

        topPanel.add(homeButton);
        topPanel.add(backButton);
        topPanel.add(saveButton);

        return topPanel;
    }

    /**
    * Constructor of stats panel, locate at border east
    */
    private JPanel createMiniGamePanel() {
        JPanel miniGamePanel = new JPanel(new BorderLayout());
        miniGamePanel.setOpaque(false);

        poopButton = new JButton();
        poopButton.setIcon(new ImageIcon(getClass().getResource("images/poop.png")));
        poopButton.setPreferredSize(new Dimension(120, 120));
        poopButton.setVisible(false);

        poopButton.addActionListener(e -> {
            boolean temp = false;
        	if(isSleeping == true) {
        		temp = true;
        	}
            
        	isSleeping = false;
        	game.getPlayer().getActiveSlot().getPet().setPooped(true);
            game.collectPoop();
            isSleeping = temp;
            coinCount = game.getPlayer().getActiveSlot().getCoins();
            coinLabel.setText(String.valueOf(coinCount));
            poopButton.setVisible(false);
        });

        miniGamePanel.add(poopButton);
        return miniGamePanel;
    }

    /**
    * Drop the poop
    */
    private void startPoopTimer() {
        poopSpawnTimer = new Timer();
        poopSpawnTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> poopButton.setVisible(true));
            }
        }, 0, 1 * 15 * 1000);
    }

    /**
    * Timer of status
    */
    private void startStatTimers() {
        statTimers = new Timer();

        statTimers.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    if (!isDead && !isSleeping) {
                        sleepBar.setValue(Math.max(0, sleepBar.getValue() - 5));
                        updatePetImageByState();
                        checkHealthDrop();
                    }
                });
            }
        }, 60 * 1000, 60 * 1000);

        statTimers.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    if (!isDead) {
                        int hunger = hungerBar.getValue();
                        hungerBar.setValue(Math.max(0, hunger - 5));
                        if (hunger <= 25) {
                            happinessBar.setValue(Math.max(0, happinessBar.getValue() - 5));
                        }
                        updatePetImageByState();
                        checkHealthDrop();
                    }
                });
            }
        }, 30 * 1000, 30 * 1000);
    }

    /**
    * Change pet image to DEAD when Health is 0
    */
    private void checkHealthDrop() {
        if (!isDead && (sleepBar.getValue() == 0 || hungerBar.getValue() == 0 || happinessBar.getValue() == 0)) {
            int currentHealth = Math.max(0, healthBar.getValue() - 25);
            healthBar.setValue(currentHealth);
            if (currentHealth == 0) {
                sleepBar.setValue(0);
                hungerBar.setValue(0);
                happinessBar.setValue(0);
                isDead = true;

                if(pet.getPetType().equals(PetType.CAT)) {
                    updatePetImage("images/CatDead.png");
                }else if (pet.getPetType().equals(PetType.DOG)) {
                    updatePetImage("images/DogDead.png");
                }else {
                    updatePetImage("images/HamsterDead.png");
                }


                JOptionPane.showMessageDialog(null, "RIP\nGone but not forgotten\n2025 - 2025");
            }
        }
    }

    /**
    * Change pet images base on PetType and state
    */
    private void updatePetImageByState() {
        if(pet.getPetType().equals(PetType.CAT)) {
            if (isDead) return;
            if (isSleeping) {
                updatePetImage("images/CatSleep.png");
            } else if (hungerBar.getValue() <= 25) {
                updatePetImage("images/CatHungry.png");
            } else if (happinessBar.getValue() < 50) {
                updatePetImage("images/CatAngry.png");
            } else {
                updatePetImage("images/CatNormal.png");
            }
        }else if (pet.getPetType().equals(PetType.DOG)) {
            if (isDead) return;
            if (isSleeping) {
                updatePetImage("images/DogSleep.png");
            } else if (hungerBar.getValue() <= 25) {
                updatePetImage("images/DogHungry.png");
            } else if (happinessBar.getValue() < 50) {
                updatePetImage("images/DogAngry.png");
            } else {
                updatePetImage("images/DogNormal.png");
            }
        }else {
            if (isDead) return;
            if (isSleeping) {
                updatePetImage("images/HamsterSleep.png");
            } else if (hungerBar.getValue() <= 25) {
                updatePetImage("images/HamsterHungry.png");
            } else if (happinessBar.getValue() < 50) {
                updatePetImage("images/HamsterAngry.png");
            } else {
                updatePetImage("images/HamsterNormal.png");
            }
        }
    }

    /**
    * Update image of pet
    */
    private void updatePetImage(String imagePath) {
        petLabel.setIcon(new ImageIcon(getClass().getResource(imagePath)));
    }

    /**
     * Gets the game instance
     * @return the game instance
     */
    public Game getGame() {
        return this.game;
    }

    /**
     * Updates the UI components to reflect current pet stats
     */
    public void updateUI() {
        healthBar.setValue(pet.getHealth());
        sleepBar.setValue(pet.getSleepiness());
        hungerBar.setValue(pet.getFullness());
        happinessBar.setValue(pet.getHappiness());

        coinCount = game.getPlayer().getActiveSlot().getCoins();
        coinLabel.setText(Integer.toString(coinCount));
        score = game.getPlayer().getActiveSlot().getScore();
        scoreLabel.setText(Integer.toString(score));

        updatePetImageByState();

        revalidate();
        repaint();
    }

    /**
    * Make the pet state normal
    */
    private void unsleep() {
    	isSleeping = false;
    	game.getPlayer().getActiveSlot().getPet().setState(PetState.NORMAL);
    }
    
    /**
    * Make the pet state sleep
    */
    private void asleep() {
    	isSleeping = true;
    	game.getPlayer().getActiveSlot().getPet().setState(PetState.SLEEPING);
    }


    public static void main(String[] args) {
        new PetGameScreen();
    }
}

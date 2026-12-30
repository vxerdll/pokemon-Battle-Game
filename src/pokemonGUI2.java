
package src;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.File;

public class pokemonGUI2 {

  static Font fredokaBold;
  static Font fredokaSemiBold;
  static Font fredokaRegular;

  static Color cream = new Color(0xF4E4CE);
  static Color cardColor = new Color(0xFFF9EF);
  static Color brown = new Color(0x553A2B);
  static Color borderColor = new Color(0xBB8C67);
  static Color selectedColor = new Color(0xE1D8C4);

  static String[] pokemonNames = {
      "Charmander", "Vulpix", "Growlithe",
      "Squirtle", "Psyduck", "Poliwag",
      "Bulbasaur", "Oddish", "Chikorita"
  };

  static String[] pokemonImages = {
      "charmander.png", "vulpix.png", "growlithe.png",
      "squirtle.png", "psyduck.png", "poliwag.png",
      "bulbasaur.png", "oddish.png", "chikorita.png"
  };

  static String[] pokemonTypes = {
      "FIRE", "FIRE", "FIRE",
      "WATER", "WATER", "WATER",
      "GRASS", "GRASS", "GRASS"
  };

  static Color[] typeColors = {
      new Color(0xD95B32),
      new Color(0xD95B32),
      new Color(0xD95B32),
      new Color(0x438EAD),
      new Color(0x438EAD),
      new Color(0x438EAD),
      new Color(0x548C4D),
      new Color(0x548C4D),
      new Color(0x548C4D)
  };

  static JProgressBar player1HP;
  static JProgressBar player1Energy;

  static JProgressBar player2HP;
  static JProgressBar player2Energy;

  static JLabel battleMessage;
  static JLabel attackEffect;
  static JLabel turnLabel;

  static JButton normalAttackButton;
  static JButton specialAttackButton;
  static JButton potionButton;

  static int[] selectedPokemon = { -1, -1 }; // hadi -1 brk bach n3rf bli ma5irch
  static String[] trainerNames = { "player 1", "player 2" };

  static dresseur player1;
  static dresseur player2;

  public static void main(String[] args) throws Exception {

    fredokaBold = Font.createFont(
        Font.TRUETYPE_FONT,
        new File("assets/fonts/Fredoka-Bold.ttf")).deriveFont(24f);

    fredokaSemiBold = Font.createFont(
        Font.TRUETYPE_FONT,
        new File("assets/fonts/Fredoka-SemiBold.ttf")).deriveFont(19f);

    fredokaRegular = Font.createFont(
        Font.TRUETYPE_FONT,
        new File("assets/fonts/Fredoka-Regular.ttf")).deriveFont(15f);
    ImageIcon logo = new ImageIcon("assets/backgrounds/LOGO1.jpg");

    JFrame frame = new JFrame("Pokemon Game");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setIconImage(logo.getImage());

    CardLayout cardLayout = new CardLayout();
    JPanel cards = new JPanel(cardLayout);

    JPanel menuPanel = createMenuPage(cardLayout, cards);
    JPanel setupPanel = createSetupPage(cardLayout, cards);
    JPanel helpPanel = createHelpPage(cardLayout, cards);
    JPanel battlePanel = createBattlePage(cardLayout, cards);

    // Create pages
    cards.add(menuPanel, "menu");
    cards.add(setupPanel, "setup");
    cards.add(helpPanel, "help");
    cards.add(battlePanel, "battle");

    // Show the window

    // Frame
    frame.setContentPane(cards);
    cards.setPreferredSize(new Dimension(1100, 620));
    frame.pack();
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
  }

  static JPanel createMenuPage(CardLayout cardLayout, JPanel cards) {
    BackgroundPanel menuPanel = new BackgroundPanel("assets/backgrounds/background.jpg");
    menuPanel.setLayout(null);

    RoundButton start_button = new RoundButton(
        "PLAY", new Color(0xE9B957));
    start_button.setForeground(new Color(0xFFFFFF));
    start_button.setFont(fredokaBold);
    start_button.setBounds(420, 353, 260, 56);
    start_button.setVerticalAlignment(SwingConstants.CENTER);
    start_button.setHorizontalAlignment(SwingConstants.CENTER);

    RoundButton howplay_button = new RoundButton(
        "HOW TO PLAY", new Color(0xF3E4C5));
    howplay_button.setForeground(new Color(0x633044));
    howplay_button.setFont(fredokaSemiBold);
    howplay_button.setBounds(420, 421, 260, 44);
    howplay_button.setVerticalAlignment(SwingConstants.CENTER);
    howplay_button.setHorizontalAlignment(SwingConstants.CENTER);

    menuPanel.add(start_button);
    menuPanel.add(howplay_button);

    start_button.addActionListener(e -> {
      cardLayout.show(cards, "setup");
    });

    howplay_button.addActionListener(e -> {
      cardLayout.show(cards, "help");
    });
    return menuPanel;
  }

  static JPanel createSetupPage(CardLayout cardLayout, JPanel cards) {

    JPanel setupPanel = new JPanel();
    setupPanel.setLayout(null);
    setupPanel.setBackground(cream);

    JLabel title = new JLabel("Choose your Trainers");

    title.setBounds(300, 10, 500, 40);
    title.setFont(fredokaBold);
    title.setForeground(brown);
    title.setHorizontalAlignment(SwingConstants.CENTER);

    setupPanel.add(title);

    JButton backButton = new JButton("Back");

    backButton.setBounds(20, 12, 90, 36);
    backButton.setFont(fredokaSemiBold);
    backButton.setForeground(brown);
    backButton.setBackground(cardColor);
    backButton.setBorder(new LineBorder(borderColor, 2, true));
    backButton.setFocusPainted(false);

    backButton.addActionListener(e -> {
      cardLayout.show(cards, "menu");
    });

    setupPanel.add(backButton);

    JPanel player1 = createPlayerPanel("Player 1", 0);
    player1.setBounds(15, 60, 527, 490);

    JPanel player2 = createPlayerPanel("Player 2", 1);
    player2.setBounds(558, 60, 527, 490);

    setupPanel.add(player1);
    setupPanel.add(player2);

    JButton continueButton = new JButton("CONTINUE");

    continueButton.setBounds(375, 562, 350, 46);
    continueButton.setFont(fredokaBold);
    continueButton.setForeground(Color.WHITE);
    continueButton.setBackground(new Color(0xBB8C67));
    continueButton.setBorder(new LineBorder(brown, 2, true));
    continueButton.setFocusPainted(false);

    continueButton.addActionListener(e -> {
      cardLayout.show(cards, "battle");
    });

    setupPanel.add(continueButton);

    return setupPanel;
  }

  static JPanel createHelpPage(CardLayout cardLayout, JPanel cards) {
    JPanel helpPanel = new JPanel();
    helpPanel.setBackground(cream);

    JButton backButton = new JButton("Back");

    backButton.setBounds(20, 12, 90, 36);
    backButton.setFont(fredokaSemiBold);
    backButton.setForeground(brown);
    backButton.setBackground(cardColor);
    backButton.setBorder(new LineBorder(borderColor, 2, true));
    backButton.setFocusPainted(false);

    backButton.addActionListener(e -> {
      cardLayout.show(cards, "menu");
    });

    helpPanel.setLayout(null);
    helpPanel.add(backButton);
    return helpPanel;
  }

  static JPanel createPlayerPanel(String playerName, int playerIndex) {

    JPanel panel = new JPanel();
    panel.setLayout(null);
    panel.setBackground(cardColor);

    panel.setBorder(
        new LineBorder(borderColor, 3, true));

    // Player title

    JLabel title = new JLabel(playerName);

    title.setBounds(20, 8, 200, 30);
    title.setFont(fredokaBold);
    title.setForeground(brown);

    panel.add(title);

    // Trainer name label

    JLabel nameLabel = new JLabel("Trainer name");

    nameLabel.setBounds(20, 40, 200, 20);
    nameLabel.setFont(fredokaRegular);
    nameLabel.setForeground(brown);

    panel.add(nameLabel);

    // box li yktbo fih

    JTextField nameField = new JTextField();

    nameField.setBounds(20, 62, 487, 34);
    nameField.setFont(fredokaRegular);
    nameField.setBackground(new Color(0xFFFFFF));
    nameField.setForeground(brown);
    nameField.setBorder(
        new LineBorder(borderColor, 2, true));

    panel.add(nameField);

    JPanel pokemonGrid = new JPanel();

    pokemonGrid.setLayout(new GridLayout(3, 3, 8, 8));

    pokemonGrid.setBackground(cardColor);

    pokemonGrid.setBounds(20, 106, 487, 370);

    // Pokemon selection taa3 cards al trainer

    for (int i = 0; i < pokemonNames.length; i++) {

      final int index = i;

      JButton pokemonButton = new JButton();
      pokemonButton.setOpaque(true);
      pokemonButton.setContentAreaFilled(true);
      pokemonButton.setFocusPainted(false);

      pokemonGrid.add(pokemonButton);

      pokemonButton.setLayout(null);
      pokemonButton.setBackground(cardColor);

      pokemonButton.setBorder(
          new LineBorder(borderColor, 2, true));

      pokemonButton.setFocusPainted(false);

      // Pokemon image lkl wa7d

      ImageIcon originalImage = new ImageIcon(
          "assets/pokemon/" + pokemonImages[i]);

      Image resizedImage = originalImage.getImage()
          .getScaledInstance(62, 62, Image.SCALE_SMOOTH);

      JLabel imageLabel = new JLabel(
          new ImageIcon(resizedImage));

      imageLabel.setBounds(38, 4, 80, 62);

      pokemonButton.add(imageLabel);

      JLabel pokemonLabel = new JLabel(pokemonNames[i]);

      pokemonLabel.setBounds(2, 68, 153, 22);
      pokemonLabel.setFont(fredokaSemiBold);
      pokemonLabel.setForeground(brown);
      pokemonLabel.setHorizontalAlignment(
          SwingConstants.CENTER);

      pokemonButton.add(pokemonLabel);

      JLabel typeLabel = new JLabel(pokemonTypes[i]);

      typeLabel.setBounds(38, 92, 80, 18);
      typeLabel.setFont(fredokaRegular);
      typeLabel.setForeground(Color.WHITE);
      typeLabel.setBackground(typeColors[i]);
      typeLabel.setOpaque(true);
      typeLabel.setHorizontalAlignment(
          SwingConstants.CENTER);

      pokemonButton.add(typeLabel);

      // Selection action

      pokemonButton.addActionListener(e -> {

        for (Component component : pokemonGrid.getComponents()) {

          if (component instanceof JButton) {

            component.setBackground(cardColor);

            ((JButton) component).setBorder(
                new LineBorder(borderColor, 2, true));
          }
        }
        pokemonButton.setBackground(selectedColor);

        pokemonButton.setBorder(
            new LineBorder(brown, 4, true));

        selectedPokemon[playerIndex] = index;

        System.out.println(
            playerName + " selected " + pokemonNames[index]);
      });

    }

    panel.add(pokemonGrid);

    return panel;
  }

  static JPanel createBattlePage(CardLayout cardLayout, JPanel cards) {

    BackgroundPanel battlePanel = new BackgroundPanel(
        "assets/backgrounds/battle.jpg");

    battlePanel.setLayout(null);

   
    // 1. Top section: Player information

    // 2. Middle section: Pokemon images

    // 3. Bottom section: Battle message and buttons

    // 4. Attack effect

    
    return battlePanel;
  }

  static JPanel createWinnerPage() {
    return null;
  }
}

class RoundButton extends JButton {

  private Color buttonColor;

  RoundButton(String text, Color color) {
    super(text);

    buttonColor = color;

    setContentAreaFilled(false);
    setFocusPainted(false);
    setBorderPainted(false);
    setOpaque(false);
    setForeground(Color.WHITE);

  }

  @Override
  protected void paintComponent(Graphics g) {

    Graphics2D g2 = (Graphics2D) g.create();

    g2.setRenderingHint(
        RenderingHints.KEY_ANTIALIASING,
        RenderingHints.VALUE_ANTIALIAS_ON);

    g2.setColor(buttonColor);

    g2.fillRoundRect(
        0, 0, getWidth(), getHeight(), 30, 30);

    g2.dispose();

    super.paintComponent(g);
  }
}

class BackgroundPanel extends JPanel {

  private Image background;

  BackgroundPanel(String imagePath) {
    background = new ImageIcon(imagePath).getImage();
    setLayout(null);
  }

  @Override
  protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    g.drawImage(
        background,
        0, 0,
        getWidth(),
        getHeight(),
        this);
  }

}

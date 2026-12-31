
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

  static JButton player1NormalButton;
  static JButton player1SpecialButton;
  static JButton player1PotionButton;

  static JButton player2NormalButton;
  static JButton player2SpecialButton;
  static JButton player2PotionButton;

  static int[] selectedPokemon = { -1, -1 }; // hadi -1 brk bach n3rf bli ma5irch
  static String[] trainerNames = { "player 1", "player 2" };

  static dresseur player1;
  static dresseur player2;

  // hado ista5dmthm fi {battle} pokemeon lazm bach n9dr n3dlhm

  static JLabel player1NameLabel;
  static JLabel player2NameLabel;

  static JLabel player1PokemonLabel;
  static JLabel player2PokemonLabel;

  static JLabel player1ImageLabel;
  static JLabel player2ImageLabel;

  static JTextField[] nameFields = new JTextField[2];

  static boolean player1Turn = true;

  static JLabel winnerNameLabel;
  static JLabel winnerPokemonLabel;
  static JLabel winnerImageLabel;

  static CardLayout cardLayout;
  static JPanel cards;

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

    cardLayout = new CardLayout();
    cards = new JPanel(cardLayout);

    JPanel menuPanel = createMenuPage(cardLayout, cards);
    JPanel setupPanel = createSetupPage(cardLayout, cards);
    JPanel helpPanel = createHelpPage(cardLayout, cards);
    JPanel battlePanel = createBattlePage(cardLayout, cards);
    JPanel winnerPanel = createWinnerPage(cardLayout, cards);

    cards.add(menuPanel, "menu");
    cards.add(setupPanel, "setup");
    cards.add(helpPanel, "help");
    cards.add(battlePanel, "battle");
    cards.add(winnerPanel, "winner");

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

      if (selectedPokemon[0] == -1 || selectedPokemon[1] == -1) {
        JOptionPane.showMessageDialog(
            setupPanel,
            "Both players must choose a Pokemon!");
        return;
      }

      // hna njib asmawaat la3ibinn
      String name1 = nameFields[0].getText().trim();
      String name2 = nameFields[1].getText().trim();

      if (name1.isEmpty() || name2.isEmpty()) {
        JOptionPane.showMessageDialog(
            setupPanel,
            "Please enter both trainer names!");
        return;
      }

      pokemon pokemon1 = createPokemon(selectedPokemon[0]);
      pokemon pokemon2 = createPokemon(selectedPokemon[1]);

      pokemonGUI2.player1 = new dresseur(name1, pokemon1);
      // hna drt pokemonGUI2 bach java
      // t3rf bli hada mtghir 3am machi player 1 nta3 JPanel!!(al dresseur)
      pokemonGUI2.player2 = new dresseur(name2, pokemon2);

      System.out.println("Player 1: " + pokemonGUI2.player1.getName());
      System.out.println("Pokemon 1: " + pokemonGUI2.player1.getPokemon().name);

      System.out.println("Player 2: " + pokemonGUI2.player2.getName());
      System.out.println("Pokemon 2: " + pokemonGUI2.player2.getPokemon().name);

      player1Turn = true;
      updateBattlePage();// hnaaaa winn yt3dlo m3lomat l battle page al defult
      updateTurnButtons();
      cardLayout.show(cards, "battle"); // ydini l battle
    });

    setupPanel.add(continueButton);

    return setupPanel;
  }

  static JPanel createHelpPage(CardLayout cardLayout, JPanel cards) {

    JPanel helpPanel = new JPanel();
    helpPanel.setLayout(null);
    helpPanel.setBackground(cream);

    
    JButton backButton = new JButton("BACK");

    backButton.setBounds(25, 20, 100, 38);
    backButton.setFont(fredokaSemiBold);
    backButton.setForeground(brown);
    backButton.setBackground(cardColor);
    backButton.setBorder(new LineBorder(borderColor, 2, true));
    backButton.setFocusPainted(false);

    backButton.addActionListener(e -> {
      cardLayout.show(cards, "menu");
    });

    helpPanel.add(backButton);

    
    JLabel title = new JLabel("HOW TO PLAY");

    title.setBounds(300, 15, 500, 55);
    title.setFont(fredokaBold.deriveFont(35f));
    title.setForeground(brown);
    title.setHorizontalAlignment(SwingConstants.CENTER);

    helpPanel.add(title);

    
    JLabel subtitle = new JLabel("Everything you need to know before the battle!");

    subtitle.setBounds(250, 65, 600, 25);
    subtitle.setFont(fredokaRegular);
    subtitle.setForeground(new Color(0x8C684F));
    subtitle.setHorizontalAlignment(SwingConstants.CENTER);

    helpPanel.add(subtitle);

    
    JLabel chooseTitle = new JLabel("1. CHOOSE YOUR POKEMON");

    chooseTitle.setBounds(70, 120, 450, 30);
    chooseTitle.setFont(fredokaBold);
    chooseTitle.setForeground(brown);

    helpPanel.add(chooseTitle);

    JLabel chooseText = new JLabel(
        "<html>Each player chooses one Pokemon<br>" +
            "and enters their trainer name.</html>");

    chooseText.setBounds(70, 155, 450, 50);
    chooseText.setFont(fredokaRegular);
    chooseText.setForeground(brown);

    helpPanel.add(chooseText);

    
    JLabel typesTitle = new JLabel("2. POKEMON TYPES");

    typesTitle.setBounds(70, 220, 450, 30);
    typesTitle.setFont(fredokaBold);
    typesTitle.setForeground(brown);

    helpPanel.add(typesTitle);

    JLabel fire = new JLabel("FIRE  >  GRASS");
    fire.setBounds(70, 260, 150, 30);
    fire.setFont(fredokaSemiBold);
    fire.setForeground(new Color(0xD95B32));
    helpPanel.add(fire);

    JLabel water = new JLabel("WATER  >  FIRE");
    water.setBounds(230, 260, 150, 30);
    water.setFont(fredokaSemiBold);
    water.setForeground(new Color(0x438EAD));
    helpPanel.add(water);

    JLabel grass = new JLabel("GRASS  >  WATER");
    grass.setBounds(390, 260, 170, 30);
    grass.setFont(fredokaSemiBold);
    grass.setForeground(new Color(0x548C4D));
    helpPanel.add(grass);

   
    JLabel actionsTitle = new JLabel("3. BATTLE ACTIONS");

    actionsTitle.setBounds(620, 120, 400, 30);
    actionsTitle.setFont(fredokaBold);
    actionsTitle.setForeground(brown);

    helpPanel.add(actionsTitle);

    JLabel normal = new JLabel("NORMAL ATTACK");

    normal.setBounds(620, 160, 200, 25);
    normal.setFont(fredokaSemiBold);
    normal.setForeground(new Color(0xBB8C67));

    helpPanel.add(normal);

    JLabel normalText = new JLabel("A regular attack. No energy required.");

    normalText.setBounds(620, 187, 400, 25);
    normalText.setFont(fredokaRegular);
    normalText.setForeground(brown);

    helpPanel.add(normalText);

    JLabel special = new JLabel("SPECIAL ATTACK");

    special.setBounds(620, 225, 200, 25);
    special.setFont(fredokaSemiBold);
    special.setForeground(new Color(0xD95B32));

    helpPanel.add(special);

    JLabel specialText = new JLabel("A stronger attack that costs 20 energy.");

    specialText.setBounds(620, 252, 400, 25);
    specialText.setFont(fredokaRegular);
    specialText.setForeground(brown);

    helpPanel.add(specialText);

    JLabel potion = new JLabel("POTION");

    potion.setBounds(620, 290, 200, 25);
    potion.setFont(fredokaSemiBold);
    potion.setForeground(new Color(0x548C4D));

    helpPanel.add(potion);

    JLabel potionText = new JLabel(
        "<html>Restores 25 HP. You have 3 potions<br>" +
            "during the battle.</html>");

    potionText.setBounds(620, 317, 400, 45);
    potionText.setFont(fredokaRegular);
    potionText.setForeground(brown);

    helpPanel.add(potionText);

    JLabel turnsTitle = new JLabel("4. TAKE TURNS");

    turnsTitle.setBounds(70, 350, 450, 30);
    turnsTitle.setFont(fredokaBold);
    turnsTitle.setForeground(brown);

    helpPanel.add(turnsTitle);

    JLabel turnsText = new JLabel(
        "<html>Players take turns. Only the current player's<br>" +
            "buttons are enabled.</html>");

    turnsText.setBounds(70, 385, 450, 50);
    turnsText.setFont(fredokaRegular);
    turnsText.setForeground(brown);

    helpPanel.add(turnsText);

    JLabel winnerTitle = new JLabel("5. HOW TO WIN");

    winnerTitle.setBounds(620, 400, 400, 30);
    winnerTitle.setFont(fredokaBold);
    winnerTitle.setForeground(brown);

    helpPanel.add(winnerTitle);

    JLabel winnerText = new JLabel(
        "<html>Reduce your opponent's HP to zero<br>" +
            "to become the winner!</html>");

    winnerText.setBounds(620, 435, 400, 50);
    winnerText.setFont(fredokaRegular);
    winnerText.setForeground(brown);

    helpPanel.add(winnerText);

   
    JLabel goodLuck = new JLabel("GOOD LUCK, TRAINERS!");

    goodLuck.setBounds(350, 535, 400, 40);
    goodLuck.setFont(fredokaBold.deriveFont(25f));
    goodLuck.setForeground(new Color(0xBB8C67));
    goodLuck.setHorizontalAlignment(SwingConstants.CENTER);

    helpPanel.add(goodLuck);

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
    nameFields[playerIndex] = nameField;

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

    JButton backButton = new JButton("Back");

    backButton.setBounds(20, 12, 90, 36);
    backButton.setFont(fredokaSemiBold);
    backButton.setForeground(brown);
    backButton.setBackground(cardColor);
    backButton.setBorder(new LineBorder(borderColor, 2, true));
    backButton.setFocusPainted(false);

    backButton.addActionListener(e -> {
      cardLayout.show(cards, "setup");
    });

    battlePanel.add(backButton);

    JLabel player2HPLabel = new JLabel("HP");
    player2HPLabel.setBounds(1035, 65, 35, 20);
    player2HPLabel.setFont(fredokaSemiBold);
    player2HPLabel.setForeground(Color.white);
    battlePanel.add(player2HPLabel);

    player2HP = new JProgressBar(0, 100);
    player2HP.setBounds(815, 65, 220, 18);
    player2HP.setValue(100);
    player2HP.setForeground(new Color(0x548C4D));
    player2HP.setBackground(new Color(0xE1D8C4));
    player2HP.setBorderPainted(false);
    battlePanel.add(player2HP);

    JLabel player2EnergyLabel = new JLabel("Energy");
    player2EnergyLabel.setBounds(1010, 92, 55, 20);
    player2EnergyLabel.setFont(fredokaSemiBold);
    player2EnergyLabel.setForeground(Color.white);
    battlePanel.add(player2EnergyLabel);

    player2Energy = new JProgressBar(0, 100);
    player2Energy.setBounds(815, 92, 190, 14);
    player2Energy.setValue(100);
    player2Energy.setForeground(new Color(0x438EAD));
    player2Energy.setBackground(new Color(0xE1D8C4));
    player2Energy.setBorderPainted(false);
    battlePanel.add(player2Energy);

    JLabel player1HPLabel = new JLabel("HP");
    player1HPLabel.setBounds(30, 65, 35, 20);
    player1HPLabel.setFont(fredokaSemiBold);
    player1HPLabel.setForeground(Color.white);
    battlePanel.add(player1HPLabel);

    player1HP = new JProgressBar(0, 100);
    player1HP.setBounds(70, 65, 220, 18);
    player1HP.setValue(100);
    player1HP.setForeground(new Color(0x548C4D));
    player1HP.setBackground(new Color(0xE1D8C4));
    player1HP.setBorderPainted(false);
    battlePanel.add(player1HP);

    JLabel player1EnergyLabel = new JLabel("Energy");
    player1EnergyLabel.setBounds(30, 92, 55, 20);
    player1EnergyLabel.setFont(fredokaSemiBold);
    player1EnergyLabel.setForeground(Color.white);
    battlePanel.add(player1EnergyLabel);

    player1Energy = new JProgressBar(0, 100);
    player1Energy.setBounds(90, 92, 200, 14);
    player1Energy.setValue(100);
    player1Energy.setForeground(new Color(0x438EAD));
    player1Energy.setBackground(new Color(0xE1D8C4));
    player1Energy.setBorderPainted(false);
    battlePanel.add(player1Energy);

    player1NameLabel = new JLabel("Player 1");

    player1NameLabel.setBounds(190, 260, 220, 40);
    player1NameLabel.setFont(fredokaBold);
    player1NameLabel.setForeground(Color.white);
    player1NameLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(player1NameLabel);

    player1ImageLabel = new JLabel();

    player1ImageLabel.setBounds(180, 290, 240, 240);

    battlePanel.add(player1ImageLabel);

    player1PokemonLabel = new JLabel("Pokemon 1");

    player1PokemonLabel.setBounds(190, 515, 220, 40);
    player1PokemonLabel.setFont(fredokaBold);

    player1PokemonLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(player1PokemonLabel);

    JLabel vsLabel = new JLabel("VS");

    vsLabel.setBounds(490, 380, 120, 60);
    vsLabel.setFont(fredokaBold.deriveFont(42f));
    vsLabel.setForeground(Color.white);
    vsLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(vsLabel);

    player2NameLabel = new JLabel("Player 2");

    player2NameLabel.setBounds(690, 260, 220, 40);
    player2NameLabel.setFont(fredokaBold);
    player2NameLabel.setForeground(Color.white);
    player2NameLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(player2NameLabel);

    player2ImageLabel = new JLabel();

    player2ImageLabel.setBounds(680, 290, 240, 240);

    battlePanel.add(player2ImageLabel);

    player2PokemonLabel = new JLabel("Pokemon 2");

    player2PokemonLabel.setBounds(690, 515, 220, 40);
    player2PokemonLabel.setFont(fredokaBold);
    player2PokemonLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(player2PokemonLabel);

    turnLabel = new JLabel("PLAYER 1'S TURN");
    turnLabel.setBounds(400, 145, 300, 35);
    turnLabel.setFont(fredokaBold);
    turnLabel.setForeground(Color.white);
    turnLabel.setHorizontalAlignment(SwingConstants.CENTER);
    battlePanel.add(turnLabel);

    battleMessage = new JLabel("The battle is about to begin!");
    battleMessage.setBounds(300, 190, 500, 35);
    battleMessage.setFont(fredokaBold);
    battleMessage.setForeground(Color.white);
    battleMessage.setHorizontalAlignment(SwingConstants.CENTER);
    battlePanel.add(battleMessage);

    player1NormalButton = new JButton("NORMAL ATTACK");
    player1NormalButton.setBounds(15, 340, 150, 42);
    player1NormalButton.setFont(fredokaRegular);
    player1NormalButton.setForeground(Color.WHITE);
    player1NormalButton.setBackground(new Color(0xBB8C67));
    player1NormalButton.setFocusPainted(false);
    player1NormalButton.setBorder(new LineBorder(brown, 2, true));
    battlePanel.add(player1NormalButton);

    player1SpecialButton = new JButton("SPECIAL ATTACK");
    player1SpecialButton.setBounds(15, 395, 150, 42);
    player1SpecialButton.setFont(fredokaRegular);
    player1SpecialButton.setForeground(Color.WHITE);
    player1SpecialButton.setBackground(new Color(0xD95B32));
    player1SpecialButton.setFocusPainted(false);
    player1SpecialButton.setBorder(new LineBorder(brown, 2, true));
    battlePanel.add(player1SpecialButton);

    player1PotionButton = new JButton("POTION");
    player1PotionButton.setBounds(15, 450, 150, 42);
    player1PotionButton.setFont(fredokaRegular);
    player1PotionButton.setForeground(Color.WHITE);
    player1PotionButton.setBackground(new Color(0x548C4D));
    player1PotionButton.setFocusPainted(false);
    player1PotionButton.setBorder(new LineBorder(brown, 2, true));
    battlePanel.add(player1PotionButton);

    player2NormalButton = new JButton("NORMAL ATTACK");
    player2NormalButton.setBounds(935, 340, 150, 42);
    player2NormalButton.setFont(fredokaRegular);
    player2NormalButton.setForeground(Color.WHITE);
    player2NormalButton.setBackground(new Color(0xBB8C67));
    player2NormalButton.setFocusPainted(false);
    player2NormalButton.setBorder(new LineBorder(brown, 2, true));
    battlePanel.add(player2NormalButton);

    player2SpecialButton = new JButton("SPECIAL ATTACK");
    player2SpecialButton.setBounds(935, 395, 150, 42);
    player2SpecialButton.setFont(fredokaRegular);
    player2SpecialButton.setForeground(Color.WHITE);
    player2SpecialButton.setBackground(new Color(0xD95B32));
    player2SpecialButton.setFocusPainted(false);
    player2SpecialButton.setBorder(new LineBorder(brown, 2, true));
    battlePanel.add(player2SpecialButton);

    player2PotionButton = new JButton("POTION");
    player2PotionButton.setBounds(935, 450, 150, 42);
    player2PotionButton.setFont(fredokaRegular);
    player2PotionButton.setForeground(Color.WHITE);
    player2PotionButton.setBackground(new Color(0x548C4D));
    player2PotionButton.setFocusPainted(false);
    player2PotionButton.setBorder(new LineBorder(brown, 2, true));
    battlePanel.add(player2PotionButton);

    player1NormalButton.addActionListener(e -> normalAttack(true));
    player1SpecialButton.addActionListener(e -> specialAttack(true));
    player1PotionButton.addActionListener(e -> usePotion(true));

    player2NormalButton.addActionListener(e -> normalAttack(false));
    player2SpecialButton.addActionListener(e -> specialAttack(false));
    player2PotionButton.addActionListener(e -> usePotion(false));

    return battlePanel;
  }

  static void updateTurnButtons() {

    player1NormalButton.setEnabled(player1Turn);
    player1SpecialButton.setEnabled(player1Turn);
    player1PotionButton.setEnabled(player1Turn);

    player2NormalButton.setEnabled(!player1Turn);
    player2SpecialButton.setEnabled(!player1Turn);
    player2PotionButton.setEnabled(!player1Turn);

    if (player1Turn) {
      turnLabel.setText(player1.getName() + "'s turn");
    } else {
      turnLabel.setText(player2.getName() + "'s turn");
    }
  }

  static void finishTurn() {

    player1Turn = !player1Turn;

    updateTurnButtons();
  }

  static void normalAttack(boolean isPlayer1) {

    pokemon attacker;
    pokemon defender;

    String attackerName;
    String defenderName;

    if (isPlayer1) {
      attacker = player1.getPokemon();
      defender = player2.getPokemon();

      attackerName = player1.getName();
      defenderName = player2.getName();

    } else {
      attacker = player2.getPokemon();
      defender = player1.getPokemon();

      attackerName = player2.getName();
      defenderName = player1.getName();
    }

    int oldHP = defender.HP;

    attacker.normalAttack(
        attacker,
        defender,
        attackerName,
        defenderName,
        0,
        1);

    int damage = oldHP - defender.HP;

    battleMessage.setText(
        attacker.name + " attacked! " +
            defender.name + " lost " + damage + " HP!");

    updateBattlePage();

    if (defender.HP <= 0) {
      disableAllButtons();

      showWinner(player1Turn, cardLayout, cards);

      return;
    }

    finishTurn();
  }

  static void specialAttack(boolean isPlayer1) {

    pokemon attacker;
    pokemon defender;

    String attackerName;
    String defenderName;

    if (isPlayer1) {
      attacker = player1.getPokemon();
      defender = player2.getPokemon();

      attackerName = player1.getName();
      defenderName = player2.getName();

    } else {
      attacker = player2.getPokemon();
      defender = player1.getPokemon();

      attackerName = player2.getName();
      defenderName = player1.getName();
    }

    if (attacker.energy < 20) {
      battleMessage.setText("Not enough energy! You need 20.");
      return;
    }

    int oldHP = defender.HP;

    attacker.SpecialAttack(
        attacker,
        defender,
        attackerName,
        defenderName,
        0,
        1);

    int damage = oldHP - defender.HP;

    battleMessage.setText(
        attacker.name + " used Special Attack! " +
            defender.name + " lost " + damage + " HP!");

    updateBattlePage();

    if (defender.HP <= 0) {

      disableAllButtons();

      showWinner(player1Turn, cardLayout, cards);

      return;
    }

    finishTurn();
  }

  static void usePotion(boolean isPlayer1) {

    pokemon user;

    if (isPlayer1) {
      user = player1.getPokemon();
    } else {
      user = player2.getPokemon();
    }

    if (user.potions <= 0) {
      battleMessage.setText(user.name + " has no potions left!");
      return;
    }

    int oldHP = user.HP;

    user.usePotion(user);

    int restoredHP = user.HP - oldHP;

    battleMessage.setText(
        user.name + " restored " + restoredHP + " HP!");

    updateBattlePage();

    finishTurn();
  }

  static void disableAllButtons() {

    player1NormalButton.setEnabled(false);
    player1SpecialButton.setEnabled(false);
    player1PotionButton.setEnabled(false);

    player2NormalButton.setEnabled(false);
    player2SpecialButton.setEnabled(false);
    player2PotionButton.setEnabled(false);
  }

  static JPanel createWinnerPage(CardLayout cardLayout, JPanel cards) {

    JPanel winnerPanel = new JPanel();
    winnerPanel.setLayout(null);
    winnerPanel.setBackground(cream);

    JLabel title = new JLabel("VICTORY!");

    title.setBounds(300, 45, 500, 65);
    title.setFont(fredokaBold.deriveFont(48f));
    title.setForeground(new Color(0xBB8C67));
    title.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(title);

    winnerNameLabel = new JLabel("Player Wins!");

    winnerNameLabel.setBounds(300, 125, 500, 45);
    winnerNameLabel.setFont(fredokaBold.deriveFont(30f));
    winnerNameLabel.setForeground(brown);
    winnerNameLabel.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(winnerNameLabel);

    winnerImageLabel = new JLabel();

    winnerImageLabel.setBounds(430, 180, 240, 240);
    winnerImageLabel.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(winnerImageLabel);

    winnerPokemonLabel = new JLabel("Pokemon");

    winnerPokemonLabel.setBounds(350, 425, 400, 40);
    winnerPokemonLabel.setFont(fredokaBold.deriveFont(25f));
    winnerPokemonLabel.setForeground(brown);
    winnerPokemonLabel.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(winnerPokemonLabel);

    JLabel message = new JLabel("What an amazing battle!");

    message.setBounds(350, 465, 400, 30);
    message.setFont(fredokaRegular);
    message.setForeground(brown);
    message.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(message);

    RoundButton playAgainButton = new RoundButton(
        "PLAY AGAIN", new Color(0xBB8C67));

    playAgainButton.setBounds(320, 530, 200, 48);
    playAgainButton.setFont(fredokaSemiBold);

    winnerPanel.add(playAgainButton);

    playAgainButton.addActionListener(e -> {
      player1Turn = true;
      cardLayout.show(cards, "setup");
    });

    RoundButton menuButton = new RoundButton(
        "MAIN MENU", new Color(0xE1D8C4));

    menuButton.setBounds(560, 530, 200, 48);
    menuButton.setFont(fredokaSemiBold);
    menuButton.setForeground(brown);

    winnerPanel.add(menuButton);

    menuButton.addActionListener(e -> {
      cardLayout.show(cards, "menu");
    });

    return winnerPanel;
  }

  // y3ni bach n3dl 3la l winner page ki n3rf cchkon winner
  static void showWinner(boolean player1Wins, CardLayout cardLayout, JPanel cards) {

    dresseur winner;

    if (player1Wins) {
      winner = player1;
    } else {
      winner = player2;
    }

    winnerNameLabel.setText(winner.getName() + " WINS!");

    winnerPokemonLabel.setText(winner.getPokemon().name);

    int pokemonIndex;

    if (player1Wins) {
      pokemonIndex = selectedPokemon[0];
    } else {
      pokemonIndex = selectedPokemon[1];
    }

    ImageIcon originalImage = new ImageIcon(
        "assets/pokemon/" + pokemonImages[pokemonIndex]);

    Image resizedImage = originalImage.getImage().getScaledInstance(
        240, 240, Image.SCALE_SMOOTH);

    winnerImageLabel.setIcon(new ImageIcon(resizedImage));

    cardLayout.show(cards, "winner");
  }

  static pokemon createPokemon(int index) {

    switch (index) {

      case 0:
        return new pokemon("Charmander", "Fire", 100, 20, 10, 60);

      case 1:
        return new pokemon("Vulpix", "Fire", 90, 18, 12, 60);

      case 2:
        return new pokemon("Growlithe", "Fire", 110, 22, 8, 60);

      case 3:
        return new pokemon("Squirtle", "Water", 120, 15, 15, 60);

      case 4:
        return new pokemon("Psyduck", "Water", 95, 17, 13, 60);

      case 5:
        return new pokemon("Poliwag", "Water", 85, 19, 11, 60);

      case 6:
        return new pokemon("Bulbasaur", "Grass", 105, 16, 14, 60);

      case 7:
        return new pokemon("Oddish", "Grass", 80, 14, 16, 60);

      case 8:
        return new pokemon("Chikorita", "Grass", 115, 13, 17, 60);

      default:
        return null;
    }
  }

  static void updateBattlePage() {

    player1NameLabel.setText(pokemonGUI2.player1.getName());
    player2NameLabel.setText(pokemonGUI2.player2.getName());

    player1PokemonLabel.setText(pokemonGUI2.player1.getPokemon().name);
    player2PokemonLabel.setText(pokemonGUI2.player2.getPokemon().name);

    ImageIcon image1 = new ImageIcon(
        "assets/pokemon/" + pokemonImages[selectedPokemon[0]]);

    ImageIcon image2 = new ImageIcon(
        "assets/pokemon/" + pokemonImages[selectedPokemon[1]]);

    Image resized1 = image1.getImage().getScaledInstance(
        240, 240, Image.SCALE_SMOOTH);

    Image resized2 = image2.getImage().getScaledInstance(
        240, 240, Image.SCALE_SMOOTH);

    player1ImageLabel.setIcon(new ImageIcon(resized1));
    player2ImageLabel.setIcon(new ImageIcon(resized2));

    player1PokemonLabel.setForeground(
        typeColors[selectedPokemon[0]]);

    player2PokemonLabel.setForeground(
        typeColors[selectedPokemon[1]]);

    player1HP.setMaximum(player1.getPokemon().maxHP);
    player1HP.setValue(player1.getPokemon().HP);

    player1Energy.setMaximum(player1.getPokemon().maxEnergy);
    player1Energy.setValue(player1.getPokemon().energy);

    player2HP.setMaximum(player2.getPokemon().maxHP);
    player2HP.setValue(player2.getPokemon().HP);

    player2Energy.setMaximum(player2.getPokemon().maxEnergy);
    player2Energy.setValue(player2.getPokemon().energy);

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

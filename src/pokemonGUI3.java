package src;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.File;
import javax.sound.sampled.*;
import java.io.IOException;

public class pokemonGUI3 {

  static Clip musicClip;
  static boolean soundEnabled = true;
  static String currentMusicPath = "";
  static java.util.ArrayList<JButton> soundButtons = new java.util.ArrayList<>();

  static Font fredokaBold;
  static Font fredokaSemiBold;
  static Font fredokaRegular;

  static Color cream = new Color(0xEFE2CF);
  static Color cardColor = new Color(0xF6ECDC);
  static Color brown = new Color(0x553A2B);
  static Color borderColor = new Color(0xBB8C67);
  static Color selectedColor = new Color(0xE6CDA4);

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
      new Color(0xAE4524),
      new Color(0xAE4524),
      new Color(0xAE4524),
      new Color(0x2F6E8C),
      new Color(0x2F6E8C),
      new Color(0x2F6E8C),
      new Color(0x41703A),
      new Color(0x41703A),
      new Color(0x41703A)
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
    UIManager.put("Button.disabledText", new Color(0x2E1F16));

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
    playMusic("assets/sounds/menu.wav");
  }

  static JPanel createMenuPage(CardLayout cardLayout, JPanel cards) {
    BackgroundPanel menuPanel = new BackgroundPanel("assets/backgrounds/background.jpg");
    menuPanel.setLayout(null);

    RoundButton start_button = new RoundButton(
        "PLAY", new Color(0x8A5F42));
    start_button.setForeground(new Color(0xFFFFFF));
    start_button.setFont(fredokaBold);
    start_button.setBounds(420, 350, 260, 58);
    start_button.setVerticalAlignment(SwingConstants.CENTER);
    start_button.setHorizontalAlignment(SwingConstants.CENTER);

    RoundButton howplay_button = new RoundButton(
        "HOW TO PLAY", new Color(0xF6ECDC));
    howplay_button.setForeground(brown);
    howplay_button.setFont(fredokaSemiBold);
    howplay_button.setBounds(420, 422, 260, 48);
    howplay_button.setVerticalAlignment(SwingConstants.CENTER);
    howplay_button.setHorizontalAlignment(SwingConstants.CENTER);

    menuPanel.add(start_button);
    menuPanel.add(howplay_button);

    start_button.addActionListener(e -> {
      playSound("assets/sounds/button.wav");
      cardLayout.show(cards, "setup");
    });

    howplay_button.addActionListener(e -> {
      playSound("assets/sounds/button.wav");
      cardLayout.show(cards, "help");
    });

    addSoundButton(menuPanel);
    return menuPanel;
  }

  static JPanel createSetupPage(CardLayout cardLayout, JPanel cards) {

    JPanel setupPanel = new JPanel();
    setupPanel.setLayout(null);
    setupPanel.setBackground(cream);

    JLabel title = new JLabel("Choose your Trainers");

    title.setBounds(300, 10, 500, 42);
    title.setFont(fredokaBold.deriveFont(30f));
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
      playSound("assets/sounds/button.wav");
      cardLayout.show(cards, "menu");
    });

    setupPanel.add(backButton);

    JPanel player1 = createPlayerPanel("Player 1", 0);
    player1.setBounds(20, 62, 520, 482);

    JPanel player2 = createPlayerPanel("Player 2", 1);
    player2.setBounds(560, 62, 520, 482);

    setupPanel.add(player1);
    setupPanel.add(player2);

    JButton continueButton = new RoundButton("CONTINUE", new Color(0x8A5F42));

    continueButton.setBounds(400, 558, 300, 48);
    continueButton.setFont(fredokaBold);
    continueButton.setForeground(Color.WHITE);
    continueButton.setBackground(new Color(0x8A5F42));
    continueButton.setBorder(new LineBorder(brown, 2, true));
    continueButton.setFocusPainted(false);

    continueButton.addActionListener(e -> {
      playSound("assets/sounds/button.wav");

      if (selectedPokemon[0] == -1 || selectedPokemon[1] == -1) {
        playSound("assets/sounds/error.wav");
        JOptionPane.showMessageDialog(
            setupPanel,
            "Both players must choose a Pokemon!");
        return;
      }

      // hna njib asmawaat la3ibinn
      String name1 = nameFields[0].getText().trim();
      String name2 = nameFields[1].getText().trim();

      if (name1.isEmpty() || name2.isEmpty()) {
        playSound("assets/sounds/error.wav");
        JOptionPane.showMessageDialog(
            setupPanel,
            "Please enter both trainer names!");
        return;
      }

      pokemon pokemon1 = createPokemon(selectedPokemon[0]);
      pokemon pokemon2 = createPokemon(selectedPokemon[1]);

      pokemonGUI3.player1 = new dresseur(name1, pokemon1);
      // hna drt pokemonGUI3 bach java
      // t3rf bli hada mtghir 3am machi player 1 nta3 JPanel!!(al dresseur)
      pokemonGUI3.player2 = new dresseur(name2, pokemon2);

      System.out.println("Player 1: " + pokemonGUI3.player1.getName());
      System.out.println("Pokemon 1: " + pokemonGUI3.player1.getPokemon().name);

      System.out.println("Player 2: " + pokemonGUI3.player2.getName());
      System.out.println("Pokemon 2: " + pokemonGUI3.player2.getPokemon().name);

      player1Turn = true;
      updateBattlePage();// hnaaaa winn yt3dlo m3lomat l battle page al defult
      updateTurnButtons();
      playMusic("assets/sounds/battle.wav");
      cardLayout.show(cards, "battle"); // ydini l battle
    });

    setupPanel.add(continueButton);

    addSoundButton(setupPanel);
    return setupPanel;
  }

  static JPanel createHelpPage(CardLayout cardLayout, JPanel cards) {

    JPanel helpPanel = new JPanel();
    helpPanel.setLayout(null);
    helpPanel.setBackground(cream);

    JButton backButton = new JButton("Back");

    backButton.setBounds(20, 12, 90, 36);
    backButton.setFont(fredokaSemiBold);
    backButton.setForeground(brown);
    backButton.setBackground(cardColor);
    backButton.setBorder(new LineBorder(borderColor, 2, true));
    backButton.setFocusPainted(false);

    backButton.addActionListener(e -> {
      playSound("assets/sounds/button.wav");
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
    subtitle.setForeground(new Color(0x755440));
    subtitle.setHorizontalAlignment(SwingConstants.CENTER);

    helpPanel.add(subtitle);

    JLabel chooseTitle = new JLabel("1. CHOOSE YOUR POKEMON");

    chooseTitle.setBounds(70, 120, 450, 30);
    chooseTitle.setFont(fredokaBold);
    chooseTitle.setForeground(brown);

    helpPanel.add(chooseTitle);

    JLabel chooseText = new JLabel("Each player chooses one Pokemon and enters their trainer name.");

    chooseText.setBounds(70, 155, 450, 25);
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
    fire.setForeground(new Color(0xAE4524));
    helpPanel.add(fire);

    JLabel water = new JLabel("WATER  >  FIRE");
    water.setBounds(230, 260, 150, 30);
    water.setFont(fredokaSemiBold);
    water.setForeground(new Color(0x2F6E8C));
    helpPanel.add(water);

    JLabel grass = new JLabel("GRASS  >  WATER");
    grass.setBounds(390, 260, 170, 30);
    grass.setFont(fredokaSemiBold);
    grass.setForeground(new Color(0x41703A));
    helpPanel.add(grass);

    JLabel actionsTitle = new JLabel("3. BATTLE ACTIONS");

    actionsTitle.setBounds(620, 120, 400, 30);
    actionsTitle.setFont(fredokaBold);
    actionsTitle.setForeground(brown);

    helpPanel.add(actionsTitle);

    JLabel normal = new JLabel("NORMAL ATTACK");

    normal.setBounds(620, 160, 200, 25);
    normal.setFont(fredokaSemiBold);
    normal.setForeground(new Color(0x8A5F42));

    helpPanel.add(normal);

    JLabel normalText = new JLabel("A regular attack. No energy required.");

    normalText.setBounds(620, 187, 400, 25);
    normalText.setFont(fredokaRegular);
    normalText.setForeground(brown);

    helpPanel.add(normalText);

    JLabel special = new JLabel("SPECIAL ATTACK");

    special.setBounds(620, 225, 200, 25);
    special.setFont(fredokaSemiBold);
    special.setForeground(new Color(0xAE4524));

    helpPanel.add(special);

    JLabel specialText = new JLabel("A stronger attack that costs 20 energy.");

    specialText.setBounds(620, 252, 400, 25);
    specialText.setFont(fredokaRegular);
    specialText.setForeground(brown);

    helpPanel.add(specialText);

    JLabel potion = new JLabel("POTION");

    potion.setBounds(620, 290, 200, 25);
    potion.setFont(fredokaSemiBold);
    potion.setForeground(new Color(0x41703A));

    helpPanel.add(potion);

    JLabel potionText = new JLabel("Restores 25 HP. Each Pokemon has 3 potions.");

    potionText.setBounds(620, 317, 400, 25);
    potionText.setFont(fredokaRegular);
    potionText.setForeground(brown);

    helpPanel.add(potionText);

    JLabel turnsTitle = new JLabel("4. TAKE TURNS");

    turnsTitle.setBounds(70, 350, 450, 30);
    turnsTitle.setFont(fredokaBold);
    turnsTitle.setForeground(brown);

    helpPanel.add(turnsTitle);

    JLabel turnsText = new JLabel("Take turns. Only the current player's buttons are enabled.");

    turnsText.setBounds(70, 385, 450, 25);
    turnsText.setFont(fredokaRegular);
    turnsText.setForeground(brown);

    helpPanel.add(turnsText);

    JLabel winnerTitle = new JLabel("5. HOW TO WIN");

    winnerTitle.setBounds(620, 400, 400, 30);
    winnerTitle.setFont(fredokaBold);
    winnerTitle.setForeground(brown);

    helpPanel.add(winnerTitle);

    JLabel winnerText = new JLabel("Reduce your opponent's HP to zero to win!");

    winnerText.setBounds(620, 435, 400, 25);
    winnerText.setFont(fredokaRegular);
    winnerText.setForeground(brown);

    helpPanel.add(winnerText);

    JLabel goodLuck = new JLabel("GOOD LUCK, TRAINERS!");

    goodLuck.setBounds(350, 535, 400, 40);
    goodLuck.setFont(fredokaBold.deriveFont(25f));
    goodLuck.setForeground(new Color(0x8A5F42));
    goodLuck.setHorizontalAlignment(SwingConstants.CENTER);

    helpPanel.add(goodLuck);
    addSoundButton(helpPanel);

    return helpPanel;
  }

  static JPanel createPlayerPanel(String playerName, int playerIndex) {

    JPanel panel = new JPanel();
    panel.setLayout(null);
    panel.setBackground(cardColor);

    panel.setBorder(
        new LineBorder(borderColor, 3, true));

    JLabel title = new JLabel(playerName);

    title.setBounds(20, 8, 200, 30);
    title.setFont(fredokaBold);
    title.setForeground(brown);

    panel.add(title);

    JLabel nameLabel = new JLabel("Trainer name");

    nameLabel.setBounds(20, 40, 200, 20);
    nameLabel.setFont(fredokaRegular);
    nameLabel.setForeground(brown);

    panel.add(nameLabel);

    // box li yktbo fih

    JTextField nameField = new JTextField();
    nameFields[playerIndex] = nameField;

    nameField.setBounds(20, 62, 480, 34);
    nameField.setFont(fredokaRegular);
    nameField.setBackground(new Color(0xFFFFFF));
    nameField.setForeground(brown);
    nameField.setBorder(
        BorderFactory.createCompoundBorder(
            new LineBorder(borderColor, 2, true),
            BorderFactory.createEmptyBorder(0, 8, 0, 8)));

    panel.add(nameField);

    JPanel pokemonGrid = new JPanel();

    pokemonGrid.setLayout(new GridLayout(3, 3, 8, 8));

    pokemonGrid.setBackground(cardColor);

    pokemonGrid.setBounds(20, 106, 480, 364);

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
          .getScaledInstance(66, 66, Image.SCALE_SMOOTH);

      JLabel imageLabel = new JLabel(
          new ImageIcon(resizedImage));

      imageLabel.setBounds(37, 3, 80, 66);

      pokemonButton.add(imageLabel);

      JLabel pokemonLabel = new JLabel(pokemonNames[i]);

      pokemonLabel.setBounds(2, 69, 150, 22);
      pokemonLabel.setFont(fredokaSemiBold);
      pokemonLabel.setForeground(brown);
      pokemonLabel.setHorizontalAlignment(
          SwingConstants.CENTER);

      pokemonButton.add(pokemonLabel);

      JLabel typeLabel = new JLabel(pokemonTypes[i]);

      typeLabel.setBounds(42, 92, 70, 18);
      typeLabel.setFont(fredokaSemiBold.deriveFont(13f));
      typeLabel.setForeground(Color.WHITE);
      typeLabel.setBackground(typeColors[i]);
      typeLabel.setOpaque(true);
      typeLabel.setHorizontalAlignment(
          SwingConstants.CENTER);

      pokemonButton.add(typeLabel);

      pokemonButton.addActionListener(e -> {

        for (Component component : pokemonGrid.getComponents()) {

          if (component instanceof JButton) {
            playSound("assets/sounds/button.wav");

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
      playSound("assets/sounds/button.wav");
      cardLayout.show(cards, "setup");
    });

    battlePanel.add(backButton);

    JLabel player2HPLabel = new JLabel("HP");
    player2HPLabel.setBounds(1012, 62, 68, 22);
    player2HPLabel.setFont(fredokaSemiBold.deriveFont(15f));
    player2HPLabel.setForeground(brown);
    player2HPLabel.setBackground(cardColor);
    player2HPLabel.setOpaque(true);
    player2HPLabel.setHorizontalAlignment(SwingConstants.CENTER);
    battlePanel.add(player2HPLabel);

    player2HP = new JProgressBar(0, 100);
    player2HP.setBounds(774, 62, 230, 22);
    player2HP.setValue(100);
    player2HP.setForeground(new Color(0x548C4D));
    player2HP.setBackground(cardColor);
    player2HP.setBorder(new LineBorder(brown, 2));
    battlePanel.add(player2HP);

    JLabel player2EnergyLabel = new JLabel("Energy");
    player2EnergyLabel.setBounds(1012, 90, 68, 22);
    player2EnergyLabel.setFont(fredokaSemiBold.deriveFont(15f));
    player2EnergyLabel.setForeground(brown);
    player2EnergyLabel.setBackground(cardColor);
    player2EnergyLabel.setOpaque(true);
    player2EnergyLabel.setHorizontalAlignment(SwingConstants.CENTER);
    battlePanel.add(player2EnergyLabel);

    player2Energy = new JProgressBar(0, 100);
    player2Energy.setBounds(774, 92, 230, 18);
    player2Energy.setValue(100);
    player2Energy.setForeground(new Color(0x438EAD));
    player2Energy.setBackground(cardColor);
    player2Energy.setBorder(new LineBorder(brown, 2));
    battlePanel.add(player2Energy);

    JLabel player1HPLabel = new JLabel("HP");
    player1HPLabel.setBounds(20, 62, 68, 22);
    player1HPLabel.setFont(fredokaSemiBold.deriveFont(15f));
    player1HPLabel.setForeground(brown);
    player1HPLabel.setBackground(cardColor);
    player1HPLabel.setOpaque(true);
    player1HPLabel.setHorizontalAlignment(SwingConstants.CENTER);
    battlePanel.add(player1HPLabel);

    player1HP = new JProgressBar(0, 100);
    player1HP.setBounds(96, 62, 230, 22);
    player1HP.setValue(100);
    player1HP.setForeground(new Color(0x548C4D));
    player1HP.setBackground(cardColor);
    player1HP.setBorder(new LineBorder(brown, 2));
    battlePanel.add(player1HP);

    JLabel player1EnergyLabel = new JLabel("Energy");
    player1EnergyLabel.setBounds(20, 90, 68, 22);
    player1EnergyLabel.setFont(fredokaSemiBold.deriveFont(15f));
    player1EnergyLabel.setForeground(brown);
    player1EnergyLabel.setBackground(cardColor);
    player1EnergyLabel.setOpaque(true);
    player1EnergyLabel.setHorizontalAlignment(SwingConstants.CENTER);
    battlePanel.add(player1EnergyLabel);

    player1Energy = new JProgressBar(0, 100);
    player1Energy.setBounds(96, 92, 230, 18);
    player1Energy.setValue(100);
    player1Energy.setForeground(new Color(0x438EAD));
    player1Energy.setBackground(cardColor);
    player1Energy.setBorder(new LineBorder(brown, 2));
    battlePanel.add(player1Energy);

    player1NameLabel = new JLabel("Player 1");

    player1NameLabel.setBounds(200, 244, 200, 36);
    player1NameLabel.setFont(fredokaBold);
    player1NameLabel.setForeground(cardColor);
    player1NameLabel.setBackground(brown);
    player1NameLabel.setOpaque(true);
    player1NameLabel.setBorder(new LineBorder(borderColor, 2));
    player1NameLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(player1NameLabel);

    player1ImageLabel = new JLabel();

    player1ImageLabel.setBounds(180, 288, 240, 240);

    battlePanel.add(player1ImageLabel);

    player1PokemonLabel = new JLabel("Pokemon 1");

    player1PokemonLabel.setBounds(200, 536, 200, 36);
    player1PokemonLabel.setFont(fredokaBold);
    player1PokemonLabel.setBackground(cardColor);
    player1PokemonLabel.setOpaque(true);
    player1PokemonLabel.setBorder(new LineBorder(borderColor, 2));

    player1PokemonLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(player1PokemonLabel);

    JLabel vsLabel = new JLabel("VS");

    vsLabel.setBounds(510, 378, 80, 60);
    vsLabel.setFont(fredokaBold.deriveFont(36f));
    vsLabel.setForeground(cardColor);
    vsLabel.setBackground(brown);
    vsLabel.setOpaque(true);
    vsLabel.setBorder(new LineBorder(borderColor, 2));
    vsLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(vsLabel);

    player2NameLabel = new JLabel("Player 2");

    player2NameLabel.setBounds(700, 244, 200, 36);
    player2NameLabel.setFont(fredokaBold);
    player2NameLabel.setForeground(cardColor);
    player2NameLabel.setBackground(brown);
    player2NameLabel.setOpaque(true);
    player2NameLabel.setBorder(new LineBorder(borderColor, 2));
    player2NameLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(player2NameLabel);

    player2ImageLabel = new JLabel();

    player2ImageLabel.setBounds(680, 288, 240, 240);

    battlePanel.add(player2ImageLabel);

    player2PokemonLabel = new JLabel("Pokemon 2");

    player2PokemonLabel.setBounds(700, 536, 200, 36);
    player2PokemonLabel.setFont(fredokaBold);
    player2PokemonLabel.setBackground(cardColor);
    player2PokemonLabel.setOpaque(true);
    player2PokemonLabel.setBorder(new LineBorder(borderColor, 2));
    player2PokemonLabel.setHorizontalAlignment(SwingConstants.CENTER);

    battlePanel.add(player2PokemonLabel);

    turnLabel = new JLabel("PLAYER 1'S TURN");
    turnLabel.setBounds(380, 130, 340, 40);
    turnLabel.setFont(fredokaBold);
    turnLabel.setForeground(cardColor);
    turnLabel.setBackground(brown);
    turnLabel.setOpaque(true);
    turnLabel.setBorder(new LineBorder(borderColor, 2));
    turnLabel.setHorizontalAlignment(SwingConstants.CENTER);
    battlePanel.add(turnLabel);

    battleMessage = new JLabel("The battle is about to begin!");
    battleMessage.setBounds(220, 180, 660, 40);
    battleMessage.setFont(fredokaSemiBold);
    battleMessage.setForeground(brown);
    battleMessage.setBackground(cardColor);
    battleMessage.setOpaque(true);
    battleMessage.setBorder(new LineBorder(borderColor, 2));
    battleMessage.setHorizontalAlignment(SwingConstants.CENTER);
    battlePanel.add(battleMessage);

    player1NormalButton = new JButton("NORMAL ATTACK");
    player1NormalButton.setBounds(20, 332, 150, 44);
    player1NormalButton.setFont(fredokaSemiBold.deriveFont(15f));
    player1NormalButton.setForeground(Color.WHITE);
    player1NormalButton.setBackground(new Color(0x946C4E));
    player1NormalButton.setFocusPainted(false);
    player1NormalButton.setBorder(new LineBorder(cardColor, 2, true));
    battlePanel.add(player1NormalButton);

    player1SpecialButton = new JButton("SPECIAL ATTACK");
    player1SpecialButton.setBounds(20, 386, 150, 44);
    player1SpecialButton.setFont(fredokaSemiBold.deriveFont(15f));
    player1SpecialButton.setForeground(Color.WHITE);
    player1SpecialButton.setBackground(new Color(0xC4562F));
    player1SpecialButton.setFocusPainted(false);
    player1SpecialButton.setBorder(new LineBorder(cardColor, 2, true));
    battlePanel.add(player1SpecialButton);

    player1PotionButton = new JButton("POTION");
    player1PotionButton.setBounds(20, 440, 150, 44);
    player1PotionButton.setFont(fredokaSemiBold.deriveFont(15f));
    player1PotionButton.setForeground(Color.WHITE);
    player1PotionButton.setBackground(new Color(0x5C8A52));
    player1PotionButton.setFocusPainted(false);
    player1PotionButton.setBorder(new LineBorder(cardColor, 2, true));
    battlePanel.add(player1PotionButton);

    player2NormalButton = new JButton("NORMAL ATTACK");
    player2NormalButton.setBounds(930, 332, 150, 44);
    player2NormalButton.setFont(fredokaSemiBold.deriveFont(15f));
    player2NormalButton.setForeground(Color.WHITE);
    player2NormalButton.setBackground(new Color(0x946C4E));
    player2NormalButton.setFocusPainted(false);
    player2NormalButton.setBorder(new LineBorder(cardColor, 2, true));
    battlePanel.add(player2NormalButton);

    player2SpecialButton = new JButton("SPECIAL ATTACK");
    player2SpecialButton.setBounds(930, 386, 150, 44);
    player2SpecialButton.setFont(fredokaSemiBold.deriveFont(15f));
    player2SpecialButton.setForeground(Color.WHITE);
    player2SpecialButton.setBackground(new Color(0xC4562F));
    player2SpecialButton.setFocusPainted(false);
    player2SpecialButton.setBorder(new LineBorder(cardColor, 2, true));
    battlePanel.add(player2SpecialButton);

    player2PotionButton = new JButton("POTION");
    player2PotionButton.setBounds(930, 440, 150, 44);
    player2PotionButton.setFont(fredokaSemiBold.deriveFont(15f));
    player2PotionButton.setForeground(Color.WHITE);
    player2PotionButton.setBackground(new Color(0x5C8A52));
    player2PotionButton.setFocusPainted(false);
    player2PotionButton.setBorder(new LineBorder(cardColor, 2, true));
    battlePanel.add(player2PotionButton);

    player1NormalButton.addActionListener(e -> normalAttack(true));
    player1SpecialButton.addActionListener(e -> specialAttack(true));
    player1PotionButton.addActionListener(e -> usePotion(true));

    player2NormalButton.addActionListener(e -> normalAttack(false));
    player2SpecialButton.addActionListener(e -> specialAttack(false));
    player2PotionButton.addActionListener(e -> usePotion(false));

    addSoundButton(battlePanel);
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
    playAttackSound(false, isPlayer1);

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
      playSound("assets/sounds/error.wav");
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
    playAttackSound(true, isPlayer1);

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
      playSound("assets/sounds/error.wav");
      return;
    }

    int oldHP = user.HP;

    user.usePotion(user);
    playSound("assets/sounds/drink.wav");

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

    title.setBounds(300, 30, 500, 65);
    title.setFont(fredokaBold.deriveFont(48f));
    title.setForeground(new Color(0x8A5F42));
    title.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(title);

    winnerNameLabel = new JLabel("Player Wins!");

    winnerNameLabel.setBounds(250, 102, 600, 45);
    winnerNameLabel.setFont(fredokaBold.deriveFont(30f));
    winnerNameLabel.setForeground(brown);
    winnerNameLabel.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(winnerNameLabel);

    winnerImageLabel = new JLabel();

    winnerImageLabel.setBounds(430, 170, 240, 240);
    winnerImageLabel.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(winnerImageLabel);

    winnerPokemonLabel = new JLabel("Pokemon");

    winnerPokemonLabel.setBounds(350, 432, 400, 36);
    winnerPokemonLabel.setFont(fredokaBold.deriveFont(25f));
    winnerPokemonLabel.setForeground(brown);
    winnerPokemonLabel.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(winnerPokemonLabel);

    JLabel message = new JLabel("What an amazing battle!");

    message.setBounds(350, 470, 400, 28);
    message.setFont(fredokaRegular.deriveFont(18f));
    message.setForeground(brown);
    message.setHorizontalAlignment(SwingConstants.CENTER);

    winnerPanel.add(message);

    RoundButton playAgainButton = new RoundButton(
        "PLAY AGAIN", new Color(0x8A5F42));

    playAgainButton.setBounds(330, 526, 200, 50);
    playAgainButton.setFont(fredokaSemiBold);

    winnerPanel.add(playAgainButton);

    playAgainButton.addActionListener(e -> {
      playSound("assets/sounds/button.wav");
      player1Turn = true;
      playMusic("assets/sounds/menu.wav");
      cardLayout.show(cards, "setup");
    });

    RoundButton menuButton = new RoundButton(
        "MAIN MENU", new Color(0xDFCBAA));

    menuButton.setBounds(570, 526, 200, 50);
    menuButton.setFont(fredokaSemiBold);
    menuButton.setForeground(brown);

    winnerPanel.add(menuButton);

    menuButton.addActionListener(e -> {
      playSound("assets/sounds/button.wav");
      cardLayout.show(cards, "menu");
    });

    addSoundButton(winnerPanel);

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

    stopMusic();
    playSound("assets/sounds/victory.wav");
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

    player1NameLabel.setText(pokemonGUI3.player1.getName());
    player2NameLabel.setText(pokemonGUI3.player2.getName());

    player1PokemonLabel.setText(pokemonGUI3.player1.getPokemon().name);
    player2PokemonLabel.setText(pokemonGUI3.player2.getPokemon().name);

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

  static void playMusic(String path) {

    currentMusicPath = path;

    if (musicClip != null) {
      musicClip.stop();
      musicClip.close();
      musicClip = null;
    }

    if (!soundEnabled || path.isEmpty()) {
      return;
    }

    try {
      File file = new File(path);

      AudioInputStream audio = AudioSystem.getAudioInputStream(file);

      musicClip = AudioSystem.getClip();
      musicClip.open(audio);
      audio.close();

      setVolume(musicClip, -19f);
      musicClip.loop(Clip.LOOP_CONTINUOUSLY);

    } catch (Exception e) {
      System.out.println("Music error: " + e.getMessage());
    }
  }

  static void setVolume(Clip clip, float volume) {

    if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {

      FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);

      float min = gain.getMinimum();
      float max = gain.getMaximum();

      gain.setValue(Math.max(min, Math.min(max, volume)));
    }
  }

  static void playAttackSound(boolean special, boolean isPlayer1) {

    int index;

    if (isPlayer1) {
      index = selectedPokemon[0];
    } else {
      index = selectedPokemon[1];
    }

    String sound;

    if (index <= 2) {

      sound = special ? "firespattack.wav" : "fireattack.wav";

    } else if (index <= 5) {

      sound = special ? "waterspattack.wav" : "waterattack.wav";

    } else {

      sound = special ? "airspattack.wav" : "airattack.wav";
    }

    playSound("assets/sounds/" + sound);
  }

  static void stopMusic() {

    if (musicClip != null) {
      musicClip.stop();
      musicClip.close();
      musicClip = null;
    }

    currentMusicPath = "";
  }

  static void addSoundButton(JPanel panel) {

    JButton button = new JButton(
        soundEnabled ? "SOUND ON" : "SOUND OFF");

    button.setBounds(970, 12, 110, 36);
    button.setFont(fredokaSemiBold.deriveFont(13f));
    button.setForeground(brown);
    button.setBackground(cardColor);
    button.setBorder(new LineBorder(borderColor, 2, true));
    button.setFocusPainted(false);

    button.addActionListener(e -> toggleSound());

    soundButtons.add(button);
    panel.add(button);
  }

  static void playSound(String path) {

    if (!soundEnabled) {
      return;
    }

    try {
      File file = new File(path);
      AudioInputStream audio = AudioSystem.getAudioInputStream(file);

      Clip clip = AudioSystem.getClip();
      clip.open(audio);
      setVolume(clip,10f);

      clip.addLineListener(event -> {
        if (event.getType() == LineEvent.Type.STOP) {
          clip.close();
        }
      });

      clip.start();

    } catch (Exception e) {
      System.out.println("Sound error: " + e.getMessage());
    }
  }

  static void toggleSound() {

    soundEnabled = !soundEnabled;

    if (soundEnabled) {
      playMusic(currentMusicPath);
    } else {
      if (musicClip != null) {
        musicClip.stop();
      }
    }

    for (JButton button : soundButtons) {
      button.setText(soundEnabled ? "SOUND ON" : "SOUND OFF");
    }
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

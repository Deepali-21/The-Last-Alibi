
package thelastalibi;

import javax.swing.*;
import java.awt.*;


public class GameWindow extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainContainer;
    private GamePanel game;
    private Game gameLogic;

    public static final String MENU = "MENU";
    public static final String INSTRUCTIONS = "INSTRUCTIONS";
    public static final String STORY = "STORY";
    public static final String GAME = "GAME";
    public static final String PUZZLE = "PUZZLE";
    public static final String INTERROGATION = "INTERROGATION";
    public static final String ACCUSATION = "ACCUSATION";
    public static final String ENDING = "ENDING";

    public GameWindow() {

        setTitle("THE LAST ALIBI");
        setSize(1000, 650);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        // Create screens
        MainMenuPanel menu = new MainMenuPanel(this);

        InstructionsPanel instructions = new InstructionsPanel(this);
        StoryPanel story = new StoryPanel(this);

       gameLogic = new Game();
game = new GamePanel(this, gameLogic);
        // Temporary screens. Teammates will replace these with their own panels.
        PlaceholderPanel puzzle = new PlaceholderPanel(
            this, "PUZZLE",
            "Puzzle screen. Member 3 will replace this panel.", GAME
        );
        PlaceholderPanel interrogation = new PlaceholderPanel(
            this, "INTERROGATION",
            "Suspect interrogation. Member 4 will replace this panel.", GAME
        );
        PlaceholderPanel accusation = new PlaceholderPanel(
            this, "ACCUSATION",
            "Final accusation. Member 4 will replace this panel.", GAME
        );
        PlaceholderPanel ending = new PlaceholderPanel(
            this, "THE END",
            "Ending screen. Member 4 will replace this panel.", MENU
        );

        // Add screens
        mainContainer.add(menu, MENU);
        mainContainer.add(instructions, INSTRUCTIONS);
        mainContainer.add(story, STORY);
        mainContainer.add(game, GAME);
        mainContainer.add(puzzle, PUZZLE);
        mainContainer.add(interrogation, INTERROGATION);
        mainContainer.add(accusation, ACCUSATION);
        mainContainer.add(ending, ENDING);

        add(mainContainer);

        showScreen(MENU);
    }

    public void showScreen(String screenName) {
        cardLayout.show(mainContainer, screenName);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
    public void showMainMenu()           { showScreen(MENU); }
    public void showInstructions()       { showScreen(INSTRUCTIONS); }
    public void showStoryIntroduction()  { showScreen(STORY); }
    public void showGameScreen()         { showScreen(GAME); }
    public void showPuzzleScreen()       { showScreen(PUZZLE); }
    public void showInterrogationScreen(){ showScreen(INTERROGATION); }
    public void showAccusationScreen()   { showScreen(ACCUSATION); }
    public void showEndingScreen()       { showScreen(ENDING); }

    public void updateInventory() {
        game.refreshInventory();
    }
    
}




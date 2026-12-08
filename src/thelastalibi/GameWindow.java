
package thelastalibi;

import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainContainer;
    private JPanel endingPanel;

    private GamePanel game;
    private Game gameLogic;

    // Member 3: Actual puzzle screen
    private PuzzlePanel puzzle;

    public static final String MENU =
        "MENU";

    public static final String INSTRUCTIONS =
        "INSTRUCTIONS";

    public static final String STORY =
        "STORY";

    public static final String GAME =
        "GAME";

    public static final String PUZZLE =
        "PUZZLE";

    public static final String INTERROGATION =
        "INTERROGATION";

    public static final String ACCUSATION =
        "ACCUSATION";

    public static final String ENDING =
        "ENDING";

    public GameWindow() {

        setTitle("THE LAST ALIBI");

        setSize(1000, 650);

        setDefaultCloseOperation(
            JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setResizable(false);

        cardLayout = new CardLayout();

        mainContainer =
            new JPanel(cardLayout);

        // Create existing screens
        MainMenuPanel menu =
            new MainMenuPanel(this);

        InstructionsPanel instructions =
            new InstructionsPanel(this);

        StoryPanel story =
            new StoryPanel(this);

        // Create the shared game logic
        gameLogic = new Game();

        // Create investigation screen
        game = new GamePanel(
            this,
            gameLogic
        );

        // Member 3: Create actual puzzle screen
        puzzle = new PuzzlePanel(
            this,
            gameLogic
        );

        // Member 4: Interrogation screen
        InterrogationPanel interrogation =
            new InterrogationPanel(
                () -> showAccusationScreen(),
                () -> showGameScreen()
            );

        // Member 4: Accusation screen
        AccusationPanel accusation =
            new AccusationPanel(

                () -> gameLogic.hasClue(
                    "Hidden Company Ledger"
                )
                &&
                gameLogic.hasClue(
                    "Secret Handwritten Note"
                ),

                won -> showEnding(won),

                () -> showGameScreen()
            );

        // Register screens with CardLayout
        mainContainer.add(menu, MENU);

        mainContainer.add(
            instructions,
            INSTRUCTIONS
        );

        mainContainer.add(story, STORY);

        mainContainer.add(game, GAME);

        mainContainer.add(puzzle, PUZZLE);

        mainContainer.add(
            interrogation,
            INTERROGATION
        );

        mainContainer.add(
            accusation,
            ACCUSATION
        );

        add(mainContainer);

        showScreen(MENU);
    }

    // Display a registered screen
    public void showScreen(String screenName) {

        cardLayout.show(
            mainContainer,
            screenName
        );
    }

    public void showMessage(String message) {

        JOptionPane.showMessageDialog(
            this,
            message
        );
    }

    public void showMainMenu() {

        showScreen(MENU);
    }

    public void showInstructions() {

        showScreen(INSTRUCTIONS);
    }

    public void showStoryIntroduction() {

        showScreen(STORY);
    }

    public void showGameScreen() {

        updateInventory();

        showScreen(GAME);
    }

    // Preserve existing no-argument method
    public void showPuzzleScreen() {

        showPuzzleScreen("P1");
    }

    // Member 3: Open a specific puzzle
    public void showPuzzleScreen(
        String puzzleId) {

        if (
            gameLogic.getPuzzle(puzzleId)
            == null
        ) {

            showMessage("Puzzle not found.");

            return;
        }

        puzzle.loadPuzzle(puzzleId);

        showScreen(PUZZLE);
    }

    public void showInterrogationScreen() {

        showScreen(INTERROGATION);
    }

    public void showAccusationScreen() {

        showScreen(ACCUSATION);
    }

    public void showEndingScreen() {

        showScreen(ENDING);
    }

    // Refresh the visible inventory
    public void updateInventory() {

        game.refreshInventory();
    }

    // Member 4: Display ending
    public void showEnding(boolean won) {

        if (endingPanel != null) {

            mainContainer.remove(
                endingPanel
            );
        }

        endingPanel = new EndingPanel(

            won,

            () -> {

                gameLogic.startNewGame();

                updateInventory();

                showScreen(MENU);
            }
        );

        mainContainer.add(
            endingPanel,
            ENDING
        );

        showScreen(ENDING);
    }
}
